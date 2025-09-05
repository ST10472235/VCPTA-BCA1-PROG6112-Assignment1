/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bossbattlegame;

import java.util.Scanner;
import java.util.Random;

/**
 * Reference List:
 * Ferrel, Java Textbook
 * Exadv1, Space Station 13
 * https://stackoverflow.com/questions/11583502/declare-final-variable-but-set-later
 * https://www.geeksforgeeks.org/java/logging-in-java
 * 
 * @author lab_services_student
 */
public class BossBattleGame {
    // Game constants which can be edited to alter balance
    static final int PLAYER_START_HP = 30;
    static final int PLAYER_START_MANA = 10;
    static final int BOSS_START_HP = 40;
    static final int HEAL_MANA_COST = 2;
    static final int MIN_DAMAGE = 1;
    static final int MAX_DAMAGE = 6;
    static final int MIN_HEAL = 3;
    static final int MAX_HEAL = 7;
    static final int MIN_MANA_RESTORE = 1;
    static final int MAX_MANA_RESTORE = 2;
    
    // Game state variables
    int playerHealth;
    int playerMana;
    int bossHealth;
    Random randomGenerator;
    Scanner inputScanner;
    boolean isGameRunning;
    int turnCount;
    
    // Array to store game history for potential replay feature
    String[] gameHistory;
    int historyIndex;
    
    /**
     * Constructor initializes the game state with proper values
     */
    public BossBattleGame() {
        playerHealth = PLAYER_START_HP;
        playerMana = PLAYER_START_MANA;
        bossHealth = BOSS_START_HP;
        randomGenerator = new Random();
        inputScanner = new Scanner(System.in);
        isGameRunning = true;
        turnCount = 0;
        
        // Initialize game history array with a reasonable size
        gameHistory = new String[100];
        historyIndex = 0;
    }
    
    /**
     * Main game loop that controls the flow of the game
     */
    public void startGame() {
        displayWelcomeMessage();
        
        // Main game loop
        while (isGameRunning) {
            turnCount++;
            addToHistory("Turn " + turnCount + " begins.");
            
            displayGameStats();
            
            // Check game over conditions
            if (isPlayerDefeated()) {
                handlePlayerDefeat();
                break;
            }
            
            if (isBossDefeated()) {
                handleBossDefeat();
                break;
            }
            
            // Execute player turn
            executePlayerTurn();
            
            // Execute boss turn if boss is still alive
            if (bossHealth > 0) {
                executeBossTurn();
            }
        }
        
        // Clean up resources
        inputScanner.close();
        displayGameHistory();
    }
    
    /**
     * Displays a welcome message
     */
    private void displayWelcomeMessage() {
        System.out.println("==========================================");
        System.out.println("           BOSS BATTLE GAME");
        System.out.println("==========================================");
        System.out.println("Player starts with: " + PLAYER_START_HP + " HP | " + PLAYER_START_MANA + " Mana");
        System.out.println("Boss starts with: " + BOSS_START_HP + " HP");
        System.out.println("==========================================");
    }
    
    /**
     * Displays current player and boss stats
     */
    private void displayGameStats() {
        System.out.println("\n-----------------------------");
        System.out.println("TURN " + turnCount);
        System.out.println("-----------------------------");
        System.out.println("Player: " + playerHealth + " HP | " + playerMana + " Mana");
        System.out.println("Boss:   " + bossHealth + " HP");
        System.out.println("-----------------------------");
    }
    
    /**
     * Handles the player's turn and action selection
     */
    private void executePlayerTurn() {
        System.out.println("\nYour turn! Choose an action:");
        System.out.println("1. Attack");
        System.out.println("2. Heal (2 Mana)");
        System.out.println("3. Restore Mana");
        System.out.print("Enter your choice (1-3): ");
        
        int choice = getValidatedChoice(1, 3);
        
        switch (choice) {
            case 1:
                performPlayerAttack();
                break;
            case 2:
                performPlayerHeal();
                break;
            case 3:
                performManaRestoration();
                break;
        }
        
        addToHistory("Player chose action " + choice);
    }
    
    /**
     * Performs player attack action with random damage
     * @return The amount of damage dealt
     */
    private int performPlayerAttack() {
        int damage = generateRandomValue(MIN_DAMAGE, MAX_DAMAGE);
        bossHealth -= damage;
        System.out.println("You attack the boss for " + damage + " damage!");
        addToHistory("Player attacked for " + damage + " damage");
        return damage;
    }
    
    /**
     * Performs player heal action with random healing
     * @return The amount of health restored, or -1 if failed
     */
    private int performPlayerHeal() {
        if (playerMana >= HEAL_MANA_COST) {
            int healAmount = generateRandomValue(MIN_HEAL, MAX_HEAL);
            playerHealth += healAmount;
            playerMana -= HEAL_MANA_COST;
            System.out.println("You heal yourself for " + healAmount + " HP! (-" + HEAL_MANA_COST + " Mana)");
            addToHistory("Player healed for " + healAmount + " HP");
            return healAmount;
        } else {
            System.out.println("Not enough mana to heal! You need " + HEAL_MANA_COST + " Mana.");
            addToHistory("Player failed to heal (insufficient mana)");
            return -1; // Indicates failure
        }
    }
    
    /**
     * Performs mana restoration with random mana gain
     * @return The amount of mana restored
     */
    private int performManaRestoration() {
        int manaGain = generateRandomValue(MIN_MANA_RESTORE, MAX_MANA_RESTORE);
        playerMana += manaGain;
        System.out.println("You focus and restore " + manaGain + " Mana!");
        addToHistory("Player restored " + manaGain + " mana");
        return manaGain;
    }
    
    /**
     * Handles the boss's turn with attack action
     * @return The amount of damage dealt by the boss
     */
    private int executeBossTurn() {
        int damage = generateRandomValue(MIN_DAMAGE, MAX_DAMAGE);
        playerHealth -= damage;
        System.out.println("The boss attacks you for " + damage + " damage!");
        addToHistory("Boss attacked for " + damage + " damage");
        return damage;
    }
    
    /**
     * Generates a random value between min and max
     * @param min The minimum value
     * @param max The maximum value
     * @return A random integer between min and max
     */
    private int generateRandomValue(int min, int max) {
        return randomGenerator.nextInt(max - min + 1) + min;
    }
    
    /**
     * Validates user input to ensure it's within the specified range
     * @param min The minimum valid value
     * @param max The maximum valid value
     * @return A validated user choice
     */
    private int getValidatedChoice(int min, int max) {
        while (true) {
            try {
                int choice = Integer.parseInt(inputScanner.nextLine());
                if (choice >= min && choice <= max) {
                    return choice;
                } else {
                    System.out.print("Please enter a number between " + min + " and " + max + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }
    
    /**
     * Checks if player is defeated
     * @return True if player health is 0 or below
     */
    private boolean isPlayerDefeated() {
        return playerHealth <= 0;
    }
    
    /**
     * Checks if boss is defeated
     * @return True if boss health is 0 or below
     */
    private boolean isBossDefeated() {
        return bossHealth <= 0;
    }
    
    /**
     * Handles player defeat scenario
     */
    private void handlePlayerDefeat() {
        System.out.println("\n==========================================");
        System.out.println("   You have been defeated! Game Over!");
        System.out.println("   The boss remains victorious with " + bossHealth + " HP");
        System.out.println("==========================================");
        addToHistory("Player was defeated");
    }
    
    /**
     * Handles boss defeat scenario
     */
    private void handleBossDefeat() {
        System.out.println("\n==========================================");
        System.out.println("   Congratulations! You defeated the boss!");
        System.out.println("   You survived with " + playerHealth + " HP");
        System.out.println("   It took you " + turnCount + " turns");
        System.out.println("==========================================");
        addToHistory("Boss was defeated in " + turnCount + " turns");
    }
    
    /**
     * Adds a message to the game history array
     * @param message The message to add to history
     */
    private void addToHistory(String message) {
        if (historyIndex < gameHistory.length) {
            gameHistory[historyIndex] = message;
            historyIndex++;
        }
    }
    
    /**
     * Displays the game history
     */
    private void displayGameHistory() {
        System.out.println("\n--- Game History ---");
        for (int i = 0; i < historyIndex; i++) {
            System.out.println(gameHistory[i]);
        }
    }
    
    /**
     * Main method to start the game
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        BossBattleGame game = new BossBattleGame();
        game.startGame();
    }
}
