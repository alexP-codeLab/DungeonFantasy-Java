package com.github.alexpcodelab.dungeonfantasy.model;
import com.github.alexpcodelab.dungeonfantasy.model.contracts.IAttackable;
import com.github.alexpcodelab.dungeonfantasy.model.contracts.IEnemy;

public class Boss implements IAttackable, IEnemy {

    // Boss scaling has been significantly reduced to make the level 5 encounter challenging but winnable.
    private static final double STATS_MULTIPLIER_PER_LEVEL = 0.10; // Was 0.2

    private String name;
    private double health;
    private double damage;
    private final double baseHealth;
    private final double baseDamage;
    private boolean isDefeated;
    private int level;

    public Boss(String name, double baseHealth, double baseDamage) {
        this.name = name;
        this.baseHealth = baseHealth;
        this.baseDamage = baseDamage;
        this.health = baseHealth;
        this.damage = baseDamage;
        this.isDefeated = false;
    }
    
    @Override
    public void setLevel(int level) {
        this.level = level;
        this.damage = this.baseDamage * (1 + STATS_MULTIPLIER_PER_LEVEL * this.level);
        this.health = this.baseHealth * (1 + STATS_MULTIPLIER_PER_LEVEL * this.level);
    }
    
    @Override
    public String attack(IAttackable target) {
        target.setHealth(target.getHealth() - this.damage);
        return "";
    }
    
    @Override
    public void setHealth(double newHealth) {
        if (newHealth <= 0) {
            this.health = 0;
        } else {
            this.health = newHealth;
        }
    }
    
    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getHealth() {
        return health;
    }

    public double getDamage() {
        return damage;
    }
    
    public double getBaseHealth() {
        return baseHealth;
    }

    public double getBaseDamage() {
        return baseDamage;
    }

    @Override
    public boolean isDefeated() {
        return isDefeated;
    }

    @Override
    public void setAsDefeated() {
        this.isDefeated = true;
    }
}