// Defines the contract for all enemy types in the game, including bosses.
// This allows the game to manage different kinds of enemies through a common interface.
package com.github.alexpcodelab.dungeonfantasy.model.contracts;

public interface IEnemy {

    /**
     * Sets the enemy's level, which typically scales its stats.
     * @param level The new level for the enemy.
     */
    void setLevel(int level);

    /**
     * Checks if the enemy has been defeated.
     * @return true if the enemy's health is 0 or less, false otherwise.
     */
    boolean isDefeated();

    /**
     * Marks the enemy as defeated.
     */
    void setAsDefeated();

    /**
     * Gets the current health of the enemy.
     * @return The current health points.
     */
    double getHealth();

    /**
     * Gets the name of the enemy.
     * @return The enemy's name.
     */
    String getName();
}