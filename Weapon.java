public class Weapon {
    private String namaSenjata;
    private int bonusAttack;

    public Weapon() {
        this.namaSenjata = "Bare Hands";
        this.bonusAttack = 0;
    }

    public Weapon(String namaSenjata, int bonusAttack) {
        this.namaSenjata = namaSenjata;
        this.bonusAttack = bonusAttack;
    }

    public String getNamaSenjata() { return namaSenjata; }
    public int getBonusAttack() { return bonusAttack; }

    public void tampilkanInfo() {
        System.out.printf("Weapon: %s (+%d ATK)%n", namaSenjata, bonusAttack);
    }
}