import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

// listener napravljen na mjestu gdje se registruje, bez posebne klase
public class AnonimnaKlasa extends JFrame {
    private int brojKlikova = 0;
    public AnonimnaKlasa() {
        super("Anonimna klasa");
        setLayout(new FlowLayout());
        JButton dugme = new JButton("Klikni");
        JLabel labela = new JLabel("Klikova: 0");
        dugme.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                brojKlikova++;
                labela.setText("Klikova: " + brojKlikova);
            }
        });
        add(dugme);
        add(labela);
        setSize(300, 120);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String[] args) {
        new AnonimnaKlasa();
    }
}
