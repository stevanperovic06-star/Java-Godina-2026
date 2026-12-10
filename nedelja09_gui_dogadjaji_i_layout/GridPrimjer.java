import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;

// 2 reda, 3 kolone, razmak 10px
public class GridPrimjer extends JFrame {
    public GridPrimjer() {
        super("GridLayout primjer");
        setLayout(new GridLayout(2, 3, 10, 10));
        for (int i = 1; i <= 6; i++)
            add(new JButton(String.valueOf(i)));
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String[] args) {
        new GridPrimjer();
    }
}
