package com.github.alexpcodelab.dungeonfantasy.model;
import java.util.Objects;

// Represents a skill or ability that a player can acquire to boost their stats.
public class Skill {

    private String name;
    private double damageBonus;
    private double healthBonus;
    private double healthRegenBonus;
    private int critChanceBonus;

    public Skill(String name, double damageBonus, double healthBonus, double healthRegenBonus, int critChanceBonus) {
        this.name = name;
        this.damageBonus = damageBonus;
        this.healthBonus = healthBonus;
        this.healthRegenBonus = healthRegenBonus;
        this.critChanceBonus = critChanceBonus;
    }

    @Override
    public String toString() {
        // This method builds a descriptive string for the skill based on the bonuses it provides.
        StringBuilder description = new StringBuilder();
        description.append(name).append(".\n");

        if (damageBonus > 0) {
            description.append("Improves damage by ").append(damageBonus).append(" points. ");
        }
        if (healthBonus > 0) {
            description.append("Improves health by ").append(healthBonus).append(" points. ");
        }
        if (healthRegenBonus > 0) {
            description.append("Improves health regeneration by ").append(healthRegenBonus).append(" points. ");
        }
        if (critChanceBonus > 0) {
            description.append("Improves critical chance by ").append(critChanceBonus).append(" points. ");
        }

        return description.toString().trim();
    }
    
    // Getters for the skill bonuses.
    public String getName() {
        return name;
    }

    public double getDamageBonus() {
        return damageBonus;
    }

    public double getHealthBonus() {
        return healthBonus;
    }

    public double getHealthRegenBonus() {
        return healthRegenBonus;
    }

    public int getCritChanceBonus() {
        return critChanceBonus;
    }

    // Overridden equals and hashCode to allow for skill comparison based on name,
    // which is useful for preventing duplicate skills if needed in the future.
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Skill other = (Skill) obj;
        return Objects.equals(name, other.name);
    }
}