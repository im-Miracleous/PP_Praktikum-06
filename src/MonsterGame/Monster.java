/*
 * PRAKTIKUM 06 "IN234 Paradigma Pemrograman"
 * Nama Program : MonsterGame.Monster
 * Deskripsi    : Class Monster yang akan menghadapi Hero. Stats dari Monster (Health & Strength) digenerasi secara random.
 * Penulis      : Miracle Steven Gerrald
 * NRP          : 2472019
 */

package MonsterGame;

public class Monster extends GameCharacter {
    private boolean flyingUnit;

    /*public Monster() {
        this.maxHealth = (int) (Math.random() * (50 - 10 + 1) + 10);
        this.currentHealth = maxHealth;
        this.baseStrength = (int) (Math.random() * (20 - 5 + 1) + 5);
    }*/

    public boolean isFlyingUnit() {
        return flyingUnit;
    }

    public void setFlyingUnit(boolean flyingUnit) {
        this.flyingUnit = flyingUnit;
    }

    public void attackEnemy(GameCharacter gameCharacter) {
        double damage = Math.floor(Math.random() * this.currentStrength * 3);
        gameCharacter.currentHealth -= (int) damage;
        System.out.printf("Monster do %d damage to hero. ", (int) damage);
    }
}
