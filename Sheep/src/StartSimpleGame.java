import javax.swing.*;

public class StartSimpleGame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StratPlane();
        });
    }
}