import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;

public class IzborFonta extends JFrame {
    private JLabel labela;
    private JRadioButton arial;
    private JRadioButton serif;
    public IzborFonta() {
        super("Izbor fonta");
        setLayout(new FlowLayout());
        labela = new JLabel("Primjer teksta");
        arial = new JRadioButton("Arial");
        serif = new JRadioButton("Serif");
        // u grupi moze biti izabrano samo jedno
        ButtonGroup grupa = new ButtonGroup();
        grupa.add(arial);
        grupa.add(serif);
        ObradjivacFonta listener = new ObradjivacFonta();
        arial.addItemListener(listener);
        serif.addItemListener(listener);
        add(labela);
        add(arial);
        add(serif);
        setSize(350, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    private class ObradjivacFonta implements ItemListener {
        public void itemStateChanged(ItemEvent e) {
            if (arial.isSelected())
                labela.setFont(new Font("Arial", Font.PLAIN, 20));
            if (serif.isSelected())
                labela.setFont(new Font("Serif", Font.PLAIN, 20));
        }
    }
    public static void main(String[] args) {
        new IzborFonta();
    }
}
