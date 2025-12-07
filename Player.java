import java.util.Random;

public class Player {
    private String nama;
    private String job;
    private int hp;
    private int baseAttack;
    private Weapon weapon;        // KOMPOSISI

    // Constructor default
    public Player() {
        this.nama = "NoName";
        this.job = "Adventurer";
        this.hp = 100;
        this.baseAttack = 10;
        this.weapon = new Weapon();
    }

    // Constructor tanpa weapon
    public Player(String nama, String job, int hp, int baseAttack) {
        this.nama = nama;
        this.job = job;
        this.hp = hp;
        this.baseAttack = baseAttack;
        this.weapon = new Weapon();                 // default bare hands
    }

    // Constructor lengkap dengan weapon
    public Player(String nama, String job, int hp, int baseAttack, Weapon weapon) {
        this.nama = nama;
        this.job = job;
        this.hp = hp;
        this.baseAttack = baseAttack;
        this.weapon = weapon;
    }

    // Getter & Setter
    public String getNama() { return nama; }
    public int getHp() { return hp; }
    public void setHp(int hp) { this.hp = hp; }
    public Weapon getWeapon() { return weapon; }
    public void setWeapon(Weapon weapon) { this.weapon = weapon; }

    // Total attack = base + weapon
    public int getTotalAttack() {
        return baseAttack + weapon.getBonusAttack();
    }

    public void tampilkanInfo() {
        System.out.printf("Hero: %s (%s) | HP: %d | ATK: %d → ", nama, job, hp, getTotalAttack());
        weapon.tampilkanInfo();
    }

    // Method serang (return damage yang diberikan)
    public int serang(Monster monster) {
        Random r = new Random();
        int damage = getTotalAttack() + r.nextInt(11);
        monster.terimaDamage(damage);
        return damage;
    }

    public boolean isHidup() {
        return hp > 0;
    }
}