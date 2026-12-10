import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class BoldPrimjer extends JFrame {
    private JLabel labela;
    private JCheckBox bold;
    public BoldPrimjer() {
        super("Bold primjer");
        setLayout(new FlowLayout());
        labela = new JLabel("Primjer teksta");
        labela.setFont(new Font("Arial", Font.PLAIN, 20));
        bold = new JCheckBox("Bold");
        bold.addItemListener(new ObradjivacStila());
        add(labela);
        add(bold);
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    private class ObradjivacStila implements ItemListener {
        public void itemStateChanged(ItemEvent e) {
            if (e.getStateChange() == ItemEvent.SELECTED)
                labela.setFont(new Font("Arial", Font.BOLD, 20));
            else
                labela.setFont(new Font("Arial", Font.PLAIN, 20));
        }
    }
    public static void main(String[] args) {
        new BoldPrimjer();
    }
}
