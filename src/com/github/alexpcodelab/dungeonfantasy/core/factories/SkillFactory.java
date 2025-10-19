package com.github.alexpcodelab.dungeonfantasy.core.factories;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.github.alexpcodelab.dungeonfantasy.model.Skill;

// A factory class responsible for creating and providing Skill objects.
// It categorizes skills by rarity and provides a random skill based on weighted probabilities.
public class SkillFactory {
	
	private static final int COMMON_SKILL_CHANCE = 70;
	private static final int EPIC_SKILL_CHANCE = 95;

    private static final List<Skill> commonSkills;
    private static final List<Skill> epicSkills;
    private static final List<Skill> legendarySkills;
    private static final Random random = new Random();

    // The static initializer block is used to populate the skill lists once when the class is loaded.
    static {
        commonSkills = new ArrayList<>();
        epicSkills = new ArrayList<>();
        legendarySkills = new ArrayList<>();

        // ------------------------------------
        // COMMON SKILLS
        // ------------------------------------
        commonSkills.add(new Skill("Accurate Strike", 5, 0, 0, 0));       // Damage
        commonSkills.add(new Skill("Robustness", 0, 10, 0, 0));           // Health
        commonSkills.add(new Skill("Constant Sap", 0, 0, 4.5, 0)); // Health Regen

        // ------------------------------------
        // EPIC SKILLS
        // ------------------------------------
        epicSkills.add(new Skill("Unleashed Fury", 8, 0, 0, 0));          // Damage
        epicSkills.add(new Skill("Earthbound", 0, 25, 0, 0));             // Health
        epicSkills.add(new Skill("Fountain of Vitality", 0, 0, 7.5, 0));   // Health Regen

        // ------------------------------------
        // LEGENDARY SKILLS
        // ------------------------------------
        legendarySkills.add(new Skill("Echo of Collapse", 10, 0, 0, 15)); // Damage + Crit
        legendarySkills.add(new Skill("Dragon's Heart", 0, 50, 0, 0));    // Health
        legendarySkills.add(new Skill("Phoenix Rebirth", 0, 0, 15, 0));  // Health Regen
    }

    /**
     * Gets a random skill based on a rarity system.
     * The probabilities are: 70% for Common, 25% for Epic, 5% for Legendary.
     * This makes legendary skills rare and valuable.
     * @return A randomly selected Skill.
     */
    public static Skill getRandomSkill() {
        int rarityRoll = random.nextInt(101); // 0-100

        if (rarityRoll <= COMMON_SKILL_CHANCE) {
            return commonSkills.get(random.nextInt(commonSkills.size()));
        } else if (rarityRoll <= EPIC_SKILL_CHANCE) {
            return epicSkills.get(random.nextInt(epicSkills.size()));
        } else {
            return legendarySkills.get(random.nextInt(legendarySkills.size()));
        }
    }
}