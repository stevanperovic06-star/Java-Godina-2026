import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

// Projekat 3, 
public class Game {
    private final Player player;
    private final ArrayList<Enemy> enemies;
    private final ArrayList<String> eventLog;

    public Game(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Igrač ne smije biti null");
        }
        this.player = player;
        this.enemies = new ArrayList<>();
        this.eventLog = new ArrayList<>();
    }

    public Player getPlayer() {
        return player;
    }

    public ArrayList<Enemy> getEnemies() {
        return enemies;
    }

    public ArrayList<String> getEventLog() {
        return eventLog;
    }

    public boolean checkCollision(Player p, Enemy e) {
        return p.intersects(e);
    }

    // Health ne može pasti ispod nule
    public void decreaseHealth(Player p, Enemy e) {
        int staro = p.getHealth();
        int steta = e.getEffectiveDamage();
        int novo = Math.max(0, staro - steta);
        p.setHealth(novo);
        eventLog.add("HIT: Player by " + e.getType() + " for " + steta + " -> HP " + staro + " -> " + novo);
    }

    public void addEnemy(Enemy e) {
        if (e == null) {
            throw new IllegalArgumentException("Neprijatelj ne smije biti null");
        }
        enemies.add(e);
        eventLog.add("ADDED: Enemy " + e.getType() + " at position (" + e.getX() + ", " + e.getY() + ")");
    }

    // Ne pravi razliku između velikih i malih slova
    public ArrayList<Enemy> findByType(String query) {
        ArrayList<Enemy> rezultat = new ArrayList<>();
        if (query == null) {
            return rezultat;
        }
        String trazeno = query.trim().toLowerCase();
        for (Enemy e : enemies) {
            if (e.getType().toLowerCase().contains(trazeno)) {
                rezultat.add(e);
            }
        }
        return rezultat;
    }

    public ArrayList<Enemy> collidingWithPlayer() {
        ArrayList<Enemy> uKoliziji = new ArrayList<>();
        for (Enemy e : enemies) {
            if (checkCollision(player, e)) {
                uKoliziji.add(e);
            }
        }
        return uKoliziji;
    }

    public void resolveCollisions() {
        for (Enemy e : collidingWithPlayer()) {
            decreaseHealth(player, e);
        }
    }

    public boolean isPlayerDefeated() {
        return player.isDefeated();
    }

    private String status() {
        return "STATUS: " + player + "\n\n";
    }

    private String sviNeprijatelji() {
        StringBuilder sb = new StringBuilder("NEPRIJATELJI (" + enemies.size() + "):\n");
        for (Enemy e : enemies) {
            sb.append("  ").append(e).append("\n");
        }
        return sb.toString();
    }

    private String neprijateljiUKoliziji() {
        ArrayList<Enemy> uKoliziji = collidingWithPlayer();
        StringBuilder sb = new StringBuilder("U KOLIZIJI SA IGRACEM (" + uKoliziji.size() + "):\n");
        for (Enemy e : uKoliziji) {
            sb.append("  ").append(e.getType()).append("\n");
        }
        return sb.append("\n").toString();
    }

    private String log() {
        StringBuilder sb = new StringBuilder("LOG:\n");
        for (String dogadjaj : eventLog) {
            sb.append("  ").append(dogadjaj).append("\n");
        }
        return sb.toString();
    }

    // Tekst koji GUI prikazuje u JTextArea
    public String getRezultat() {
        return status() + sviNeprijatelji() + neprijateljiUKoliziji() + log();
    }

    // Upisuje status igrača, neprijatelje u koliziji i log
    public void saveToFile(String path) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(path))) {
            writer.print(status());
            writer.print(neprijateljiUKoliziji());
            writer.print(log());
        }
    }

    // Prva linija fajla je zaglavlje i preskače se
    public static ArrayList<Enemy> loadEnemiesFromFile(String path) throws IOException {
        File fajl = new File(path);
        if (!fajl.exists()) {
            throw new FileNotFoundException("Fajl nije pronađen: " + fajl.getAbsolutePath());
        }

        ArrayList<Enemy> ucitani = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fajl))) {
            String linija = reader.readLine();
            int brojLinije = 1;

            while ((linija = reader.readLine()) != null) {
                brojLinije++;
                if (linija.trim().isEmpty()) {
                    continue;
                }
                try {
                    ucitani.add(napraviNeprijatelja(linija));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Linija " + brojLinije + " u fajlu nije ispravna: očekivan je broj");
                } catch (IllegalArgumentException e) {
                    throw new IllegalArgumentException("Linija " + brojLinije + " u fajlu nije ispravna: " + e.getMessage());
                }
            }
        }
        return ucitani;
    }

    // Format linije: tip,klasa,damage,health,x,y,oblik,sirina,visina
    private static Enemy napraviNeprijatelja(String linija) {
        String[] d = linija.split(",");
        if (d.length != 9) {
            throw new IllegalArgumentException("očekivano je 9 vrijednosti");
        }

        String tip = d[0].trim();
        String klasa = d[1].trim().toLowerCase();
        int damage = Integer.parseInt(d[2].trim());
        int health = Integer.parseInt(d[3].trim());
        int x = Integer.parseInt(d[4].trim());
        int y = Integer.parseInt(d[5].trim());
        String oblik = d[6].trim().toLowerCase();
        int sirina = Integer.parseInt(d[7].trim());
        int visina = Integer.parseInt(d[8].trim());

        Collidable kolajder;
        if (oblik.equals("rectangle")) {
            kolajder = new RectangleCollider(x, y, sirina, visina);
        } else if (oblik.equals("square")) {
            if (sirina != visina) {
                throw new IllegalArgumentException("kvadrat mora imati jednake dimenzije");
            }
            kolajder = new SquareCollider(x, y, sirina);
        } else {
            throw new IllegalArgumentException("nepoznat oblik " + oblik);
        }

        if (klasa.equals("melee")) {
            return new MeleeEnemy(tip, x, y, kolajder, damage, health);
        } else if (klasa.equals("boss")) {
            return new BossEnemy(tip, x, y, kolajder, damage, health);
        } else {
            throw new IllegalArgumentException("nepoznata klasa " + klasa);
        }
    }
}
