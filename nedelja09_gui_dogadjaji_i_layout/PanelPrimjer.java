import java.awt.Color;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JPanel;

// MouseAdapter -> ne moramo pisati svih 5 metoda MouseListener-a
public class PanelPrimjer extends JFrame {
    private JPanel panel1;
    private JPanel panel2;
    public PanelPrimjer() {
        super("Klik na panel");
        setLayout(new GridLayout(1, 2));
        panel1 = new JPanel();
        panel2 = new JPanel();
        ObradjivacMisa listener = new ObradjivacMisa();
        panel1.addMouseListener(listener);
        panel2.addMouseListener(listener);
        add(panel1);
        add(panel2);
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    private class ObradjivacMisa extends MouseAdapter {
        public void mouseClicked(MouseEvent e) {
            System.out.println("Klik na x=" + e.getX() + " y=" + e.getY());
            if (e.getSource() == panel1)
                panel1.setBackground(Color.GREEN);
            if (e.getSource() == panel2)
                panel2.setBackground(Color.ORANGE);
        }
    }
    public static void main(String[] args) {
        new PanelPrimjer();
    }
}
