package com.github.alexpcodelab.dungeonfantasy.core;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import com.github.alexpcodelab.dungeonfantasy.core.factories.BossFactory;
import com.github.alexpcodelab.dungeonfantasy.model.Enemy;
import com.github.alexpcodelab.dungeonfantasy.model.PlayerCharacter;
import com.github.alexpcodelab.dungeonfantasy.model.Skill;
import com.github.alexpcodelab.dungeonfantasy.model.contracts.IAttackable;
import com.github.alexpcodelab.dungeonfantasy.model.contracts.IEnemy;

// This class manages the state and logic for the Arcade game mode.
// It handles level progression, enemy spawning, and turn-based combat.
public class ArcadeMode {

    private PlayerCharacter player;
    private int level;
    private List<IEnemy> enemies;
    private List<IEnemy> livingEnemies;

    public ArcadeMode(PlayerCharacter player) {
        this.player = player;
        this.level = 1;
        this.enemies = new ArrayList<>();
        spawnEnemies();
    }

    /**
     * Advances the game to the next level and spawns new enemies.
     */
    public void nextLevel() {
        this.level++;
        spawnEnemies();
    }

    /**
     * Populates the level with enemies. Every 5th level, a boss appears.
     * The number of regular enemies increases with the level to raise the difficulty.
     */
    private void spawnEnemies() {
        this.enemies.clear();
        // The number of enemies scales with the level.
        int enemyCount = (int) (this.level * 1.5);
        if (enemyCount == 0) enemyCount = 1;

        // A boss appears every 5 levels, creating a special challenge.
        if (this.level > 1 && this.level % 5 == 0) {
            IEnemy boss = BossFactory.generateBoss();
            boss.setLevel(this.level);
            this.enemies.add(boss);
        } else {
            for (int i = 0; i < enemyCount; i++) {
                this.enemies.add(new Enemy(this.level));
            }
        }
        updateLivingEnemiesList();
    }

    /**
     * Executes a full turn of combat when the player chooses to attack.
     * @return A list of strings that serves as a log of the turn's events.
     */
    public List<String> executePlayerAttackTurn() {
        List<String> turnLog = new ArrayList<>();
        if (getEnemiesRemaining() == 0) {
            return turnLog; // Should not happen, but as a safeguard.
        }

        IEnemy currentEnemy = this.livingEnemies.get(0);
        
        turnLog.add("You attack " + currentEnemy.getName() + "!");
        String critMessage = player.attack((IAttackable) currentEnemy);
        if (critMessage != null && !critMessage.isEmpty()) {
            turnLog.add(critMessage);
        }

        if (currentEnemy.getHealth() <= 0) {
            currentEnemy.setAsDefeated();
            turnLog.add("You have defeated " + currentEnemy.getName() + "!");
            updateLivingEnemiesList();
        } else {
            // If the enemy survives, they attack back.
            turnLog.addAll(handleEnemyAttacks());
        }

        // After all enemies are defeated in a round, passive healing is applied.
        if (getEnemiesRemaining() == 0) {
            double healthHealed = player.applyPassiveHealing();
            if (healthHealed > 0) {
                turnLog.add(String.format("You recover %.2f health from passive regeneration.", healthHealed));
            }
        }
        return turnLog;
    }
    
    /**
     * Makes all living enemies attack the player.
     * In the current logic, only the first enemy in the list counter-attacks.
     * @return A log of the enemies' attacks.
     */
    public List<String> handleEnemyAttacks() {
        List<String> attackLog = new ArrayList<>();
        // In the current ruleset, only the current target fights back.
        if (!livingEnemies.isEmpty()) {
            IEnemy attackingEnemy = this.livingEnemies.get(0);
            attackLog.add(attackingEnemy.getName() + " fights back!");
            
            if (attackingEnemy instanceof IAttackable) {
                ((IAttackable) attackingEnemy).attack(player);
            }
        }
        return attackLog;
    }
    
    /**
     * Updates the list of living enemies, filtering out those who have been defeated.
     */
    private void updateLivingEnemiesList() {
        this.livingEnemies = this.enemies.stream()
                .filter(e -> !e.isDefeated())
                .collect(Collectors.toList());
    }

    public int getEnemiesRemaining() {
        return this.livingEnemies.size();
    }

    public int getLevel() {
        return this.level;
    }

    public IEnemy getCurrentEnemy() {
        return this.livingEnemies.isEmpty() ? null : this.livingEnemies.get(0);
    }

    public String healPlayer() {
        return this.player.heal();
    }

    public String upgradePlayerSkills(Skill chosenSkill) {
        player.applySkill(chosenSkill);
        return "\nYour skills have been enhanced!";
    }
}