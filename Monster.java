public class Monster {
    private String nama;
    private int hp;
    private int attack;

    public Monster() {
        this.nama = "Slime";
        this.hp = 30;
        this.attack = 5;
    }

    public Monster(String nama, int hp, int attack) {
        this.nama = nama;
        this.hp = hp;
        this.attack = attack;
    }

    public String getNama() { return nama; }
    public int getHp() { return hp; }
    public void setHp(int hp) { this.hp = hp; }
    public int getAttack() { return attack; }

    public void tampilkanInfo() {
        System.out.printf("Monster: %s | HP: %d | ATK: %d%n", nama, hp, attack);
    }

    public void terimaDamage(int damage) {
        this.hp -= damage;
        if (this.hp < 0) this.hp = 0;
    }

    public boolean isHidup() {
        return hp > 0;
    }
}