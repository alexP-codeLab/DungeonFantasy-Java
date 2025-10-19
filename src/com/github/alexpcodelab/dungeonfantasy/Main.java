package com.github.alexpcodelab.dungeonfantasy;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.github.alexpcodelab.dungeonfantasy.core.ArcadeMode;
import com.github.alexpcodelab.dungeonfantasy.core.factories.SkillFactory;
import com.github.alexpcodelab.dungeonfantasy.model.PlayerCharacter;
import com.github.alexpcodelab.dungeonfantasy.model.Race;
import com.github.alexpcodelab.dungeonfantasy.model.Skill;
import com.github.alexpcodelab.dungeonfantasy.model.contracts.IEnemy;

// The main class that serves as the entry point and game manager for the application.
public class Main {

    // A single scanner instance is used throughout the application to read user input.
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        showMainMenu();
        sc.close(); // It's good practice to close resources like Scanners.
    }

    /**
     * Displays the main menu and handles the user's initial choice.
     */
    public static void showMainMenu() {
        int choice = 0;
        do {
            try {
                System.out.println("============== Dungeon Fantasy ==============");
                System.out.println("1. Start Adventure (Arcade Mode)");
                System.out.println("2. Exit");
                System.out.print("Choose an option: ");
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
                choice = 0; // Reset choice to loop again.
            }
        } while (choice < 1 || choice > 2);

        switch (choice) {
            case 1:
                playArcadeMode();
                break;
            case 2:
                System.out.println("Thanks for playing. Coward!");
                break;
        }
    }
    
    /**
     * Manages the setup and main game loop for the Arcade Mode.
     */
    public static void playArcadeMode() {
        System.out.print("Enter your Hero's name: ");
        String name = sc.nextLine();
        Race chosenRace = selectRace();

        PlayerCharacter player = new PlayerCharacter(name, chosenRace);
        ArcadeMode arcade = new ArcadeMode(player);

        System.out.println("\nThe adventure of " + player.getName() + ", the " + player.getRace() + ", begins!");

        boolean isPlaying = true;
        while (isPlaying && player.getHealth() > 0) {
            System.out.println("\n---------- ROUND " + arcade.getLevel() + " ----------");

            // A boss appears every 5 levels. Announce it to the player.
            if (arcade.getLevel() > 1 && arcade.getLevel() % 5 == 0) {
                System.out.println("BEWARE! " + arcade.getCurrentEnemy().getName() + " has appeared!");
            }
            
            // The combat loop for the current round continues as long as there are enemies.
            while (arcade.getEnemiesRemaining() > 0 && player.getHealth() > 0) {
                handlePlayerAction(arcade, player);
            }
            
            // Check the outcome of the round.
            if (player.getHealth() <= 0) {
                System.out.println("\n" + "xxxxxxxxxx YOU HAVE BEEN DEFEATED xxxxxxxxxx");
                isPlaying = false;
            } else {
                System.out.println("\n!!! ROUND " + arcade.getLevel() + " COMPLETED !!! \n" );
                System.out.println(player.toString());
                
                // After each round, the player gets to choose a skill upgrade.
                System.out.println(player.toString());
                String upgradeMessage = arcade.upgradePlayerSkills(selectSkillUpgrade());
                System.out.println(upgradeMessage);
                

                System.out.print("\nDo you wish to continue to the next round (Y/N)? ");
                char continueChoice = ' ';
                String input = sc.nextLine().toUpperCase();
                if (!input.isEmpty()) {
                    continueChoice = input.charAt(0);
                }

                if (continueChoice == 'Y') {
                    arcade.nextLevel();
                    player.levelUp();
                } else {
                    isPlaying = false;
                }
            }
        }

        System.out.println("\n======== GAME OVER ========");
        System.out.println("You made it to round " + arcade.getLevel() + ".");
    }

    /**
     * Prompts the player to choose a race and returns their selection.
     */
    private static Race selectRace() {
        int choice = 0;
        Race[] races = Race.values();

        System.out.println("\n--- Choose your Race ---");
        for (int i = 0; i < races.length; i++) {
            System.out.printf("%d. %s (Health: %.0f, Damage: %.1f)\n", i + 1, races[i].name(), races[i].getHealth(), races[i].getDamage());
        }

        do {
            try {
                System.out.print("Choose an option (1-" + races.length + "): ");
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
                choice = 0;
            }
        } while (choice < 1 || choice > races.length);

        return races[choice - 1];
    }
    
    /**
     * Handles the player's action for a single turn (Attack or Heal).
     */
    private static void handlePlayerAction(ArcadeMode arcade, PlayerCharacter player) {
        char action = ' ';

        System.out.println("\n--- Your Turn ---");
        System.out.printf("Health: %.2f / %.2f\n", player.getHealth(), player.getMaxHealth());
        System.out.println("Enemies remaining: " + arcade.getEnemiesRemaining());

        IEnemy enemy = arcade.getCurrentEnemy();
        if (enemy != null) {
            System.out.println("You are facing: " + enemy.getName());
            System.out.printf("Enemy's Health: %.2f\n", enemy.getHealth());
        }

        do {
            System.out.print("Choose your action: [A]ttack | [H]eal (" + player.getRemainingHeals() + " left): ");
            String input = sc.nextLine().toUpperCase();
            if (!input.isEmpty()) {
                action = input.charAt(0);
            }

            if (action == 'A') {
                List<String> turnLog = arcade.executePlayerAttackTurn();
                turnLog.forEach(System.out::println);
            } else if (action == 'H') {
                String healMessage = arcade.healPlayer();
                System.out.println(healMessage);

                // If healing was successful (i.e., potions were available), enemies get to attack.
                if (!healMessage.contains("no healing potions")) {
                    List<String> enemyAttackLog = arcade.handleEnemyAttacks();
                    enemyAttackLog.forEach(System.out::println);
                } else {
                    action = ' '; // Invalid action, prompt again.
                }
            } else {
                System.out.println("Invalid action. Please choose A or H.");
            }
        } while (action != 'A' && action != 'H');
    }

    /**
     * Presents the player with three random skill choices and returns the selected one.
     */
    private static Skill selectSkillUpgrade() {
        // A list is created to store three random skill options for the player.
        List<Skill> options = new ArrayList<>();
        options.add(SkillFactory.getRandomSkill());
        options.add(SkillFactory.getRandomSkill());
        options.add(SkillFactory.getRandomSkill());

        System.out.println("\n--- Choose an Upgrade ---");
        for (int i = 0; i < options.size(); i++) {
            System.out.println((i + 1) + ": " + options.get(i));
        }

        int choice = 0;
        do {
            try {
                System.out.print("Choose an option (1-" + options.size() + "): ");
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
                choice = 0;
            }
        } while (choice < 1 || choice > options.size());

        // Return the selected skill from the list.
        return options.get(choice - 1);
    }
}