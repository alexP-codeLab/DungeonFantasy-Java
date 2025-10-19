// Defines the contract for any entity that can be attacked in the game.
// This ensures that both players and enemies can be treated uniformly when they are targeted.
package com.github.alexpcodelab.dungeonfantasy.model.contracts;

public interface IAttackable {

    /**
     * Executes an attack against a target.
     * @param target The entity to be attacked.
     * @return A string describing any special outcome of the attack, like a critical hit.
     */
    String attack(IAttackable target);

    /**
     * Gets the current health of the entity.
     * @return The current health points.
     */
    double getHealth();

    /**
     * Sets the entity's health to a new value.
     * This method is also responsible for handling negative health, capping it at 0.
     * @param newHealth The new health value.
     */
    void setHealth(double newHealth);
}