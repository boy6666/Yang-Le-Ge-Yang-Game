import javax.swing.*;

public class StratPlane extends JFrame {
    public StratPlane() {
        setTitle("简易羊了个羊");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 应该添加 PlayGamePlane，而不是 StratPlane
        add(new PlayGamePlane());  // 修改这里！
        setVisible(true);
    }
}