
import javax.swing.SwingUtilities;
import view.MahasiswaGUI;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MahasiswaGUI().setVisible(true);
        });
    }
}
