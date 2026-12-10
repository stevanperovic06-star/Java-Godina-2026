import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

public class FlowPrimjer extends JFrame {
    public FlowPrimjer() {
        super("FlowLayout primjer");
        setLayout(new FlowLayout(FlowLayout.LEFT));
        add(new JButton("Jedan"));
        add(new JButton("Dva"));
        add(new JButton("Tri"));
        setSize(300, 120);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String[] args) {
        new FlowPrimjer();
    }
}
