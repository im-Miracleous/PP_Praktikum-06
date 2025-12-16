/*
 * PRAKTIKUM 06 "IN234 Paradigma Pemrograman"
 * Nama Program : MonsterGame.Bow
 * Deskripsi    : Class yang menyimpan stats untuk Bow.
 * Penulis      : Miracle Steven Gerrald
 * NRP          : 2472019
 */

package MonsterGame;

public class Bow extends Item implements Weapon {
    public Bow() {
        this.name = "Bow";
    }

    @Override
    public void attack(GameCharacter character, GameCharacter target) {
        int damage = character.currentStrength - target.currentStrength;
        if (damage < 0) {
            damage = 0;
        }
        target.currentHealth -= damage;
        System.out.printf("Hero do %d damage to monster. ", damage);
    }

    @Override
    public int getDamage() {
        return 5;
    }

    @Override
    public String toString() {
        return String.format("Name=%s, Attack damage=%d", this.name, this.getDamage());
    }
}
