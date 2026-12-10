import javax.swing.JOptionPane;

public class DijalogPotvrda {
    public static void main(String[] args) {
        String unos = JOptionPane.showInputDialog(null, "Unesite broj:");
        double broj = Double.parseDouble(unos);
        int izbor = JOptionPane.showConfirmDialog(null, "Da li zelite prikaz rezultata?", "Potvrda",
                JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (izbor == JOptionPane.YES_OPTION)
            JOptionPane.showMessageDialog(null, "Kvadrat broja je: " + broj * broj);
        else if (izbor == JOptionPane.NO_OPTION)
            System.out.println("Izabrano NO");
        else if (izbor == JOptionPane.CANCEL_OPTION)
            System.out.println("Izabrano CANCEL");
    }
}
