import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;


public class TestIgra {
    public static void main(String[] args) {
        try {
            
            Player p1 = new Player("harry POTER", 12, 5, new RectangleCollider(12, 5, 40, 24), 100);
            Game g1 = pokreni(p1);
            System.out.println(g1.getRezultat());

        
            Player p2 = new Player("Marko", 100, 100, new RectangleCollider(100, 100, 40, 24), 100);
            Game g2 = pokreni(p2);
            System.out.println("Scenario 2 -> health: " + p2.getHealth()
                    + ", poražen: " + g2.isPlayerDefeated());

            // findByType bez obzira na velika/mala slova
            System.out.println("findByType(\"ORC\"): " + g2.findByType("ORC").size() + " neprijatelja");

            // Snimanje u fajl
            g1.saveToFile("rezultat.txt");
            System.out.println("Sačuvan rezultat.txt");
        } catch (IOException e) {
            System.out.println("Greška sa fajlom: " + e.getMessage());
        }

        System.out.println("\n TEST ");
        testiraj("Health 150", () -> new Player("Ana", 0, 0, new SquareCollider(0, 0, 32), 150));
        testiraj("Prazno ime", () -> new Player("   ", 0, 0, new SquareCollider(0, 0, 32), 50));
        testiraj("Kvadrat širine 0", () -> new SquareCollider(0, 0, 0));
        testiraj("Damage 120", () -> new MeleeEnemy("Troll", 0, 0, new SquareCollider(0, 0, 10), 120, 50));
        testiraj("Neispravna linija u fajlu", () {
            try (PrintWriter w = new PrintWriter(new FileWriter("enemies_los.txt"))) {
                w.println("tip,klasa,damage,health,x,y,oblik,dimenzije");
                w.println("Goblin,melee,20,60,12,5,square,32,32");
                w.println("Orc,melee,abc,80,100,100,rectangle,40,24");
            }
            Game.loadEnemiesFromFile("enemies_los.txt");
        });
        testiraj("Kvadrat sa različitim dimenzijama", () -> {
            try (PrintWriter w = new PrintWriter(new FileWriter("enemies_los.txt"))) {
                w.println("tip,klasa,damage,health,x,y,oblik,dimenzije");
                w.println("Goblin,melee,20,60,12,5,square,32,20");
            }
            Game.loadEnemiesFromFile("enemies_los.txt");
        });
        testiraj("Nepostojeći fajl", () -> Game.loadEnemiesFromFile("nema.txt"));
    }

    private static Game pokreni(Player p) throws IOException {
        Game game = new Game(p);
        ArrayList<Enemy> neprijatelji = Game.loadEnemiesFromFile("enemies.txt");
        for (Enemy e : neprijatelji) {
            game.addEnemy(e);
        }
        game.resolveCollisions();
        return game;
    }

    // Pomoćni interfejs i metoda za testiranje izuzetaka
    interface Akcija {
        void izvrsi() throws Exception;
    }

    private static void testiraj(String opis, Akcija akcija) {
        try {
            akcija.izvrsi();
            System.out.println("[GREŠKA] " + opis + ": izuzetak NIJE bačen!");
        } catch (Exception e) {
            System.out.println("[OK] " + opis + " -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
