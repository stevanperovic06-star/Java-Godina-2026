import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

// GUI samo čita formu, poziva klasu Game i prikazuje rezultat
public class GUI extends JFrame implements ActionListener {
    private static final long serialVersionUID = 1L;
    private static final String REZULTAT_FAJL = "rezultat.txt";

    private JTextField imeField;
    private JTextField healthField;
    private JTextField xField;
    private JTextField yField;
    private JComboBox<String> kolajderBox;
    private JButton pokreniButton;
    private JButton sacuvajButton;
    private JTextArea rezultatArea;

    // Ostaje null dok se igra ne pokrene
    private transient Game game;

    public GUI() {
        super("Game Setup");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 380);

        JPanel glavni = new JPanel(new BorderLayout(15, 10));
        glavni.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setContentPane(glavni);

        // Forma za unos igrača
        JPanel igracPanel = new JPanel(new GridLayout(5, 2, 10, 8));
        igracPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Igrač"),
                BorderFactory.createEmptyBorder(5, 10, 10, 10)));

        imeField = new JTextField(12);
        healthField = new JTextField(12);
        xField = new JTextField(12);
        yField = new JTextField(12);
        kolajderBox = new JComboBox<>(new String[]{"Pravougaonik 40x24", "Kvadrat 32x32"});

        igracPanel.add(new JLabel("Ime:"));
        igracPanel.add(imeField);
        igracPanel.add(new JLabel("Health (0-100):"));
        igracPanel.add(healthField);
        igracPanel.add(new JLabel("X pozicija:"));
        igracPanel.add(xField);
        igracPanel.add(new JLabel("Y pozicija:"));
        igracPanel.add(yField);
        igracPanel.add(new JLabel("Kolajder:"));
        igracPanel.add(kolajderBox);

        // Dugmad ispod forme
        JPanel dugmadPanel = new JPanel(new GridLayout(2, 1, 5, 8));
        pokreniButton = new JButton("Pokreni igru");
        sacuvajButton = new JButton("Sačuvaj");
        pokreniButton.addActionListener(this);
        sacuvajButton.addActionListener(this);
        dugmadPanel.add(pokreniButton);
        dugmadPanel.add(sacuvajButton);

        JPanel lijevo = new JPanel(new BorderLayout());
        lijevo.add(igracPanel, BorderLayout.NORTH);
        lijevo.add(dugmadPanel, BorderLayout.SOUTH);
        glavni.add(lijevo, BorderLayout.WEST);

        // Prikaz rezultata
        rezultatArea = new JTextArea();
        rezultatArea.setEditable(false);
        rezultatArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        JPanel rezultatPanel = new JPanel(new BorderLayout());
        rezultatPanel.setBorder(BorderFactory.createTitledBorder("Rezultat"));
        rezultatPanel.add(new JScrollPane(rezultatArea), BorderLayout.CENTER);
        glavni.add(rezultatPanel, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == pokreniButton) {
            pokreniIgru();
        } else if (e.getSource() == sacuvajButton) {
            sacuvaj();
        }
    }

    private void pokreniIgru() {
        game = null;
        rezultatArea.setText("");
        try {
            String ime = imeField.getText();
            int health = Integer.parseInt(healthField.getText().trim());
            int x = Integer.parseInt(xField.getText().trim());
            int y = Integer.parseInt(yField.getText().trim());

            Collidable kolajder;
            if (kolajderBox.getSelectedIndex() == 0) {
                kolajder = new RectangleCollider(x, y, 40, 24);
            } else {
                kolajder = new SquareCollider(x, y, 32);
            }

            Player player = new Player(ime, x, y, kolajder, health);
            ArrayList<Enemy> neprijatelji = Game.loadEnemiesFromFile(putanjaEnemies());

            Game novaIgra = new Game(player);
            for (Enemy en : neprijatelji) {
                novaIgra.addEnemy(en);
            }
            novaIgra.resolveCollisions();
            game = novaIgra;

            rezultatArea.setText(game.getRezultat());
            rezultatArea.setCaretPosition(0);

            String poruka;
            if (game.isPlayerDefeated()) {
                poruka = "Igrač " + player.getName() + " je poražen!";
            } else {
                poruka = "Igrač " + player.getName() + " je preživio sa " + player.getHealth() + " HP!";
            }
            JOptionPane.showMessageDialog(this, poruka, "Kraj igre", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            
            JOptionPane.showMessageDialog(this, "Health, X i Y moraju biti cijeli brojevi",
                    "Greška", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }

  
    private String putanjaEnemies() {
        if (new File("enemies.txt").exists()) {
            return "enemies.txt";
        }
        return "src/enemies.txt";
    }

    private void sacuvaj() {
        if (game == null) {
            JOptionPane.showMessageDialog(this, "Prvo pokrenite igru", "Upozorenje", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            game.saveToFile(REZULTAT_FAJL);
            JOptionPane.showMessageDialog(this, "Rezultat je sačuvan u " + REZULTAT_FAJL);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
}
