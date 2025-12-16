/*
 * PRAKTIKUM 06 "IN234 Paradigma Pemrograman"
 * Nama Program : MonsterGame.GameMap
 * Deskripsi    : Class yang menjalankan game.
 * Penulis      : Miracle Steven Gerrald
 * NRP          : 2472019
 */

package MonsterGame;

import java.util.ArrayList;
import java.util.Scanner;

public class GameMap {
    Scanner sc = new Scanner(System.in);

    private int killGoal = 10;
    private boolean endGame = false;
    private Hero hero; // Relasi Composition
    private ArrayList<Monster> monsterGraveyard; // Relasi Composition

    public GameMap(boolean endGame) {
        this.endGame = endGame;
        this.hero = new Hero();
        this.monsterGraveyard = new ArrayList<>();
    }

    public void runGame() {
        while (!endGame) {
            if (monsterGraveyard.size() >= killGoal) {
                System.out.println("You have defeated all monsters.");
                endGame = true;
            }
            else if (hero.currentHealth <= 0) {
                endGame = true;
            }
            else {
                if (Math.random() < 0.3) {
                    System.out.println("Monster found. Prepare for battle.");
                    addDelay(1000);
                    Monster monster = generateMonster();
                    battle(hero, monster);
                }
                else {
                    System.out.println("========================================");
                    System.out.println("One day passed. No monster were found.");
                    System.out.println("========================================");
                    addDelay(800);
                }
            }
        }
    }

    private void battle(Hero hero, Monster monster) {
        while (hero.currentHealth > 0 && monster.currentHealth > 0) {
            System.out.println("\n[1] Attack enemy");
            System.out.println("[2] Swap weapon");
            System.out.println("[3] Show inventory");
            System.out.println("[4] Show status");

            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    hero.attackEnemy(monster);
                    if (monster.currentHealth > 0) {
                        monster.attackEnemy(hero);
                    }
                    break;
                case 2:
                    hero.swapWeapon();
                    System.out.println("Hero swapped weapon to: " + hero.mainWeapon.toString());
                    if (monster.currentHealth > 0) {
                        monster.attackEnemy(hero);
                    }
                    break;
                case 3:
                    hero.showAllInventory();
                    break;
                case 4:
                    System.out.printf("Kill count: %d/%d%n", monsterGraveyard.size(), killGoal);
                    System.out.println(hero.getStatus());
                    System.out.println(monster.getStatus());
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
            if (hero.currentHealth <= 0) {
                System.out.println("\nYou have been defeated. Game Over!");
                endGame = true;
            }
            else if (monster.currentHealth <= 0) {
                System.out.println("\nYou have defeated a monster!");
                monsterGraveyard.add(monster);
            }
        }
    }

    private void addDelay(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private Monster generateMonster() {
        Monster monster = new Monster();

        double maxHealth = Math.floor(Math.random() * (35 - 10 + 1) + 10); // HP antara 10-35
        double baseStrength = Math.floor(Math.random() * (20 - 5 + 1) + 5); // Strength antara 5-20

        monster.maxHealth = (int) maxHealth;
        monster.currentHealth = (int) maxHealth;
        monster.baseStrength = (int) baseStrength;
        monster.currentStrength = (int) baseStrength;

        monster.setFlyingUnit(Math.random() < 0.3); // peluang muncul monster terbang = 30%

        return monster;
    }

    public static void main(String[] args) {
        GameMap game = new GameMap(false);
        game.runGame();
    }
}
