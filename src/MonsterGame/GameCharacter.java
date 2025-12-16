/*
 * PRAKTIKUM 06 "IN234 Paradigma Pemrograman"
 * Nama Program : MonsterGame.GameCharacter
 * Deskripsi    : Class yang menyimpan stats untuk karakter in-game (baik Hero atau Monster).
 * Penulis      : Miracle Steven Gerrald
 * NRP          : 2472019
 */

package MonsterGame;

public abstract class GameCharacter {
    protected int maxHealth;
    protected int currentHealth;
    protected int baseStrength;
    protected int currentStrength;

    public String getStatus() {
        return String.format("Class: %s; Health: %d/%d; Strength: %d/%d",
                this.getClass().getSimpleName(),
                this.currentHealth, this.maxHealth,
                this.currentStrength, this.baseStrength);
    }
}
