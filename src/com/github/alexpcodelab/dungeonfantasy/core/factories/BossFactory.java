package com.github.alexpcodelab.dungeonfantasy.core.factories;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.github.alexpcodelab.dungeonfantasy.model.Boss;
import com.github.alexpcodelab.dungeonfantasy.model.contracts.IEnemy;

// A factory class for creating and providing Boss enemies.
// It holds a predefined list of bosses and can generate one on demand.
public class BossFactory {

    private static final List<Boss> bossTemplates;
    private static final Random random = new Random();

    // Populates the list of boss templates.
    static {
        bossTemplates = new ArrayList<>();
        bossTemplates.add(new Boss("Ancient Dragon of the Peaks", 450, 18));
        bossTemplates.add(new Boss("Adamantite Golem", 600, 12));
        bossTemplates.add(new Boss("Draugr, Lord of the Barrows", 350, 15));
        bossTemplates.add(new Boss("Arachnolich, the Soul Weaver", 300, 25));
        bossTemplates.add(new Boss("Storm Giant", 500, 20));
        bossTemplates.add(new Boss("Kraken of the Depths", 700, 16));
    }

    /**
     * Selects a random boss from the predefined list.
     * This method creates a new instance of the boss to ensure that each encounter
     * is with a fresh, full-health boss.
     * @return A new IEnemy instance representing a Boss.
     */
    public static IEnemy generateBoss() {
        // We get a template from the list.
        Boss template = bossTemplates.get(random.nextInt(bossTemplates.size()));
        
        // Return a new Boss object based on the template's stats. This prevents
        // different boss encounters from sharing the same object instance.
        return new Boss(template.getName(), template.getBaseHealth(), template.getBaseDamage());
    }
}