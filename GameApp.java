import java.util.ArrayList;
import java.util.Scanner;

public class GameApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Party party = new Party();

        // Data awal + weapon keren
        Weapon excalibur = new Weapon("Excalibur", 45);
        Weapon flameStaff = new Weapon("Flame Staff", 35);
        Weapon ironSword = new Weapon("Iron Sword", 20);

        Player p1 = new Player("Arthur", "King", 150, 25, excalibur);
        Player p2 = new Player("Merlin", "Wizard", 90, 15, flameStaff);
        Player p3 = new Player("Lancelot", "Knight", 130, 30, ironSword);

        party.tambahPlayer(p1);
        party.tambahPlayer(p2);
        party.tambahPlayer(p3);

        // Daftar monster
        ArrayList<Monster> daftarMonster = new ArrayList<>();
        daftarMonster.add(new Monster("Goblin", 60, 12));
        daftarMonster.add(new Monster("Orc", 120, 25));
        daftarMonster.add(new Monster("Ancient Dragon", 300, 50));

        int pilihan;
        do {
            System.out.println("=====================================");
            System.out.println("     ADVENTURE REALM RPG - OOP       ");
            System.out.println("=====================================");
            System.out.println("1. Lihat Party");
            System.out.println("2. Tambah Hero Baru");
            System.out.println("3. Lihat Daftar Monster");
            System.out.println("4. Serang Monster!");
            System.out.println("5. Cari Hero");
            System.out.println("6. Ganti Senjata Hero");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine();

            switch(pilihan) {
                case 1:
                    party.tampilkanParty();
                    break;

                case 2:
                    System.out.print("Nama hero: ");
                    String nama = sc.nextLine();
                    System.out.print("Job: ");
                    String job = sc.nextLine();
                    System.out.print("HP: ");
                    int hp = sc.nextInt();
                    System.out.print("Base Attack: ");
                    int atk = sc.nextInt();
                    Player baru = new Player(nama, job, hp, atk);
                    party.tambahPlayer(baru);
                    break;

                case 3:
                    System.out.println("\n--- DAFTAR MONSTER ---");
                    for (int i = 0; i < daftarMonster.size(); i++) {
                        System.out.print((i + 1) + ". ");
                        daftarMonster.get(i).tampilkanInfo();
                    }
                    break;

                case 4:
                    party.tampilkanParty();
                    System.out.print("Pilih hero (nomor): ");
                    int idxP = sc.nextInt() - 1;
                    if (idxP < 0 || idxP >= party.getDaftarPlayer().size()) {
                        System.out.println("Hero tidak valid!");
                        break;
                    }
                    System.out.println("\nPilih target monster:");
                    for (int i = 0; i < daftarMonster.size(); i++) {
                        System.out.print((i + 1) + ". ");
                        daftarMonster.get(i).tampilkanInfo();
                    }
                    System.out.print("Pilih: ");
                    int idxM = sc.nextInt() - 1;
                    if (idxM >= 0 && idxM < daftarMonster.size()) {
                        Player attacker = party.getDaftarPlayer().get(idxP);
                        Monster target = daftarMonster.get(idxM);
                        int dmg = attacker.serang(target);
                        System.out.println("\n" + attacker.getNama() + " menyerang " + target.getNama() +
                                " → " + dmg + " damage!");
                        if (!target.isHidup()) {
                            System.out.println(target.getNama() + " telah dikalahkan!!");
                            daftarMonster.remove(idxM);
                        } else {
                            System.out.println(target.getNama() + " HP tersisa: " + target.getHp());
                        }
                    }
                    break;

                case 5:
                    System.out.print("Cari nama hero: ");
                    String cari = sc.nextLine();
                    Player found = party.cariPlayer(cari);
                    if (found != null) {
                        found.tampilkanInfo();
                    } else {
                        System.out.println("Hero tidak ditemukan!");
                    }
                    break;

                case 6: // GANTI SENJATA
                    party.tampilkanParty();
                    System.out.print("Pilih nomor hero yang ingin ganti senjata: ");
                    int idx = sc.nextInt() - 1;
                    if (idx >= 0 && idx < party.getDaftarPlayer().size()) {
                        System.out.println("Pilih senjata baru:");
                        System.out.println("1. Iron Sword     (+20 ATK)");
                        System.out.println("2. Flame Staff    (+35 ATK)");
                        System.out.println("3. Excalibur      (+45 ATK)");
                        System.out.println("4. Dragon Slayer  (+60 ATK)");
                        int ws = sc.nextInt();
                        Weapon wbaru;
                        switch (ws) {
                            case 1: wbaru = new Weapon("Iron Sword", 20); break;
                            case 2: wbaru = new Weapon("Flame Staff", 35); break;
                            case 3: wbaru = new Weapon("Excalibur", 45); break;
                            case 4: wbaru = new Weapon("Dragon Slayer", 60); break;
                            default: wbaru = new Weapon(); System.out.println("Tidak jadi ganti."); continue;
                        }
                        party.getDaftarPlayer().get(idx).setWeapon(wbaru);
                        System.out.println("Senjata berhasil diganti menjadi " + wbaru.getNamaSenjata() + "!");
                    }
                    break;

                case 0:
                    System.out.println("Terima kasih telah menjelajahi Adventure Realm!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid!");
            }
            System.out.println();
        } while (pilihan != 0);

        sc.close();
    }
}