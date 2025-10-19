package com.github.alexpcodelab.dungeonfantasy.model;
/**
 * ⚔️ Defines the playable races in the game.
 * Each race has unique base stats for health and damage, which determine
 * the character's starting archetype and playstyle.
 */
public enum Race {

    /** A versatile and balanced choice, ideal for beginners. */
    HUMAN(120, 10),
    /** A bruiser with high health and strong attacks, a solid fighter. */
    ORC(150, 12),

    // --- Tank Archetypes (High Health, Moderate Damage) ---
    /** The classic tank: very resilient with decent damage. */
    DWARF(160, 10),
    /** A pure tank with immense health but reduced damage, focused on survivability. */
    STONE_GOLEM(200, 8),
    /** Similar to the Golem, a specialist in enduring large amounts of damage. */
    ROCK_TROLL(200, 8),

    // --- DPS / "Glass Cannon" Archetypes (High Damage, Low Health) ---
    /** The main "glass cannon": hits hard but is fragile. */
    ELF(100, 15),
    /** Small but fierce, a risky choice with good damage for aggressive players. */
    GOBLIN(90, 14),
    /** A more extreme version of the Elf, with higher damage in exchange for less health. */
    DARK_ELF(90, 17),
    /** The highest-risk option: features the game's highest attack power for the lowest health. */
    SKELETON(80, 18);

    /** The base health of the race. */
    private final double health;
    /** The base damage of the race. */
    private final double damage;

    /**
     * Constructor to initialize the stats for each race.
     * @param health The starting health.
     * @param damage The starting damage.
     */
    Race(double health, double damage) {
        this.health = health;
        this.damage = damage;
    }

    /**
     * Gets the base health of the race.
     * @return The health value.
     */
    public double getHealth() {
        return this.health;
    }

    /**
     * Gets the base damage of the race.
     * @return The damage value.
     */
    public double getDamage() {
        return this.damage;
    }
}