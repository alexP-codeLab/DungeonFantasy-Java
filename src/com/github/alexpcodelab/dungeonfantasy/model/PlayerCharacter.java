package com.github.alexpcodelab.dungeonfantasy.model;
import java.util.Random;

import com.github.alexpcodelab.dungeonfantasy.model.contracts.IAttackable;

/**
 * Represents the player's character in the game.
 * This class manages all player-related stats, actions, and progression,
 * such as health, damage, leveling up, and combat abilities.
 */
public class PlayerCharacter implements IAttackable {

    /** A constant defining the fixed amount of health restored by a single healing potion. */
    private static final double POTION_HEAL_AMOUNT = 25;

    private String name;
    private double health;
    private double damage;
    private int characterLevel;
    private double healthRegen;
    private int critChance;
    private int remainingHeals;
    private Race race;
    private double maxHealth;

    /**
     * Constructs a new PlayerCharacter at the start of the game.
     * Initializes stats based on the chosen race and sets default values for level and resources.
     *
     * @param name The name of the character.
     * @param race The chosen race, which determines base stats.
     */
    public PlayerCharacter(String name, Race race) {
        this.name = name;
        this.race = race;
        this.characterLevel = 1;
        this.critChance = 0;
        this.maxHealth = race.getHealth();
        this.health = race.getHealth();
        this.damage = race.getDamage();
        this.healthRegen = 0;
        this.remainingHeals = 3;
    }
    
    /**
     * Performs an attack against a specified target.
     * Damage is calculated based on the character's stats, with a chance for a critical hit
     * which deals 50% bonus damage.
     *
     * @param target The entity to be attacked.
     * @return A string log message, indicating if the attack was a "CRITICAL HIT!", otherwise empty.
     */
    @Override
    public String attack(IAttackable target) {
        String attackLog = "";
        double totalDamage = this.damage;
        
        if (isCriticalHit()) {
            totalDamage *= 1.5;
            attackLog = "CRITICAL HIT!";
        }
        
        target.setHealth(target.getHealth() - totalDamage);
        return attackLog;
    }

    /**
     * Applies the bonuses from a chosen skill to enhance the character's stats.
     *
     * @param newSkill The skill to be applied.
     */
    public void applySkill(Skill newSkill) {
        this.damage += newSkill.getDamageBonus();
        increaseMaxHealth(newSkill.getHealthBonus());
        this.critChance += newSkill.getCritChanceBonus();
        this.healthRegen += newSkill.getHealthRegenBonus();
    }

    /**
     * Heals the character using a potion, if any are available.
     *
     * @return A message indicating the result of the action (success or failure).
     */
    public String heal() {
        if (remainingHeals > 0) {
            useHealingPotion();
            this.remainingHeals--;
            return "You healed yourself. You have " + this.remainingHeals + " potions left.";
        } else {
            return "You have no healing potions left!";
        }
    }

    /**
     * Applies passive health regeneration at the end of a combat round.
     * The amount healed is based on the character's healthRegen stat.
     *
     * @return The amount of health that was actually recovered.
     */
    public double applyPassiveHealing() {
        if (this.healthRegen <= 0 || this.health >= this.maxHealth) {
            return 0; // No healing if regen is zero or health is already full.
        }
        double healthBefore = this.health;
        setHealth(this.health + this.healthRegen);
        return this.health - healthBefore; // Return the actual amount healed, respecting the max health cap.
    }

    /**
     * Internal helper method to apply healing from a potion.
     * Ensures that healing does not exceed the character's maximum health.
     */
    private void useHealingPotion() {
        this.health += POTION_HEAL_AMOUNT;
        if (this.health > this.maxHealth) {
            this.health = this.maxHealth;
        }
    }
    
    /**
     * Determines if an attack is a critical hit based on the character's critChance.
     * Simulates a percentage roll (0-100) against the critical chance stat.
     *
     * @return true if the attack is critical, false otherwise.
     */
    private boolean isCriticalHit() {
        Random random = new Random();
        int roll = random.nextInt(101); // Generates a number from 0 to 100
        return roll < this.critChance;
    }
    
    /**
     * Provides a formatted, human-readable string summarizing the character's current stats.
     *
     * @return A multi-line string with the character's statistics.
     */
    @Override
    public String toString() {
        return String.format(
            "--- Stats for %s (Level %d) ---\n" +
            "Health: %.2f / %.2f\n" +
            "Damage: %.2f\n" +
            "Crit. Chance: %d%%\n" +
            "Health Regen: %.2f per round",
            this.name, this.characterLevel, this.health, this.maxHealth,
            this.damage, this.critChance, this.healthRegen
        );
    }
    
    // --- Standard Getters and Setters ---
    
    public String getName() {
        return name;
    }

    @Override
    public double getHealth() {
        return health;
    }

    /**
     * Sets the character's current health.
     * The value is clamped to be between 0 and the character's maximum health.
     *
     * @param health The new health value.
     */
    @Override
    public void setHealth(double health) {
        if (health < 0) {
            this.health = 0;
        } else if (health > this.maxHealth) {
            this.health = this.maxHealth;
        } else {
            this.health = health;
        }
    }

    /**
     * Increases the character's maximum health and also heals for the same amount.
     *
     * @param amount The amount to increase max health by.
     */
    public void increaseMaxHealth(double amount) {
        this.maxHealth += amount;
        this.health += amount;
    }

    public double getDamage() {
        return damage;
    }

    /**
     * Increments the character's level by one.
     */
    public void levelUp() {
        this.characterLevel++;
    }

    public Race getRace() {
        return this.race;
    }

    public double getMaxHealth() {
        return this.maxHealth;
    }

    public int getRemainingHeals() {
        return this.remainingHeals;
    }
}