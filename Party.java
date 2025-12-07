import java.util.ArrayList;

public class Party {
    private ArrayList<Player> daftarPlayer = new ArrayList<>();

    public void tambahPlayer(Player p) {
        daftarPlayer.add(p);
        System.out.println(p.getNama() + " bergabung dengan party!");
    }

    public void tampilkanParty() {
        System.out.println("\n=== YOUR PARTY ===");
        if (daftarPlayer.isEmpty()) {
            System.out.println("Party masih kosong!");
            return;
        }
        for (int i = 0; i < daftarPlayer.size(); i++) {
            System.out.print((i + 1) + ". ");
            daftarPlayer.get(i).tampilkanInfo();
        }
        System.out.println();
    }

    public Player cariPlayer(String nama) {
        for (Player p : daftarPlayer) {
            if (p.getNama().equalsIgnoreCase(nama)) {
                return p;
            }
        }
        return null;
    }

    public ArrayList<Player> getDaftarPlayer() {
        return daftarPlayer;
    }
}