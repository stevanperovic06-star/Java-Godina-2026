import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

// isti listener na dugmetu i na polju, getSource() kaze ko je izazvao dogadjaj
public class JedanListener extends JFrame implements ActionListener {
    private JTextField polje = new JTextField(15);
    private JButton dugme = new JButton("Klikni");
    private JLabel labela = new JLabel(" ");
    public JedanListener() {
        super("Jedan listener");
        setLayout(new FlowLayout());
        add(polje);
        add(dugme);
        add(labela);
        dugme.addActionListener(this);
        polje.addActionListener(this);
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == dugme)
            labela.setText("Klik na dugme");
        if (e.getSource() == polje)
            labela.setText("Pritisnut Enter");
    }
    public static void main(String[] args) {
        new JedanListener().setVisible(true);
    }
}
