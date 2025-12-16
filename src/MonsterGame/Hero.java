/*
 * PRAKTIKUM 06 "IN234 Paradigma Pemrograman"
 * Nama Program : MonsterGame.Hero
 * Deskripsi    : Class yang berperan sebagai Hero, yang dapat menggunakan senjata untuk mengalahkan monster.
 * Penulis      : Miracle Steven Gerrald
 * NRP          : 2472019
 */

package MonsterGame;

import java.util.ArrayList;

public class Hero extends GameCharacter {
    Weapon mainWeapon; // Relasi Association
    private ArrayList<Item> inventory; // Relasi Composition

    public Hero() {
        this.inventory = new ArrayList<>();
        inventory.add(new Sword());
        inventory.add(new Bow());

        this.maxHealth = 200;
        this.currentHealth = maxHealth;
        this.baseStrength = 20;
        equip((Weapon) inventory.get(0)); // Equip Sword sbg senjata default
    }

    public void equip(Weapon weapon) {
        mainWeapon = weapon;
        currentStrength = baseStrength + mainWeapon.getDamage();
    }

    public void swapWeapon() {
        if (mainWeapon instanceof Sword) {
            equip((Weapon) inventory.get(1));
        }
        else if (mainWeapon instanceof Bow) {
            equip((Weapon)  inventory.get(0));
        }
    }

    public void showAllInventory() {
        for (Item item : inventory) {
            if (item == mainWeapon) {
                System.out.println(item.toString() + " (Equipped)");
            }
            else {
                System.out.println(item.toString());
            }
        }
    }

    public void attackEnemy(GameCharacter gameCharacter) {
        mainWeapon.attack(this, gameCharacter);
    }
}
