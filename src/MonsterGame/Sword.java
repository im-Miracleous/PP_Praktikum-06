/*
 * PRAKTIKUM 06 "IN234 Paradigma Pemrograman"
 * Nama Program : MonsterGame.Sword
 * Deskripsi    : Class yang menyimpan stats untuk Sword.
 * Penulis      : Miracle Steven Gerrald
 * NRP          : 2472019
 */

package MonsterGame;

public class Sword extends Item implements Weapon {
    public Sword() {
        this.name = "Sword";
    }

    @Override
    public void attack(GameCharacter character, GameCharacter target) {
        Monster monster = (Monster) target;
        if (monster.isFlyingUnit()) {
            System.out.println("Enemy out of range.");
        }
        else {
            int damage = character.currentStrength - target.currentStrength;
            if (damage < 0) {
                damage = 0;
            }
            target.currentHealth -= damage;
            System.out.printf("Hero do %d damage to monster. ", damage);
        }
    }

    @Override
    public int getDamage() {
        return 9;
    }

    @Override
    public String toString() {
        return String.format("Name=%s, Attack damage=%s", this.name, this.getDamage());
    }
}
