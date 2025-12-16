/*
 * PRAKTIKUM 06 "IN234 Paradigma Pemrograman"
 * Nama Program : MonsterGame.Sword
 * Deskripsi    : Interface yang menyimpan method untuk Sword dan Bow.
 * Penulis      : Miracle Steven Gerrald
 * NRP          : 2472019
 */

package MonsterGame;

public abstract interface Weapon {
    void attack(GameCharacter character, GameCharacter target);
    int getDamage();

    String toString();
}
