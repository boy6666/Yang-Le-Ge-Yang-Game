import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.List;

public class PlayGamePlane extends JPanel {  // 注意：类名应该是Panel不是Plane
    private List<CardNode> bottomCards = new ArrayList<>();

    public PlayGamePlane() {
        setLayout(null);
        setSize(800, 600);
        initCards();

        // 注意：这里已经为每个卡片添加了监听器，所以不需要类级别的mouseReleased方法
    }

    private void initCards() {
        NumCardsUtil.initCards();
        List<CardNode> cards = NumCardsUtil.getCards();

        // 简单排列：3行10列
        for (int i = 0; i < cards.size(); i++) {
            CardNode card = cards.get(i);
            int row = i / 10;
            int col = i % 10;
            card.setLocation(50 + col*60, 50 + row*60);
            add(card);

            // 为每个卡片单独添加监听器
            h h =new h();
            card.addMouseListener(h);
        }
    }
    private class h implements MouseListener
    {
        @Override
        public void mouseClicked(MouseEvent e) {}

        @Override
        public void mousePressed(MouseEvent e) {

        }

        @Override
        public void mouseReleased(MouseEvent e) {
            handleCardClick((CardNode) e.getSource());
        }

        @Override
        public void mouseEntered(MouseEvent e) {

        }

        @Override
        public void mouseExited(MouseEvent e) {

        }
    }

    private void handleCardClick(CardNode card) {
        System.out.println("点击了卡片: " + card.getText());
        moveToBottom(card);
        checkForMatches();
    }

    private void moveToBottom(CardNode card) {
        // 移动到底部卡槽
        card.setLocation(50 + bottomCards.size()*60, 450);
        bottomCards.add(card);
    }

    private void checkForMatches() {
        // 检查是否有3个相同数字（简化版，只检查最后3个）
        if (bottomCards.size() >= 3) {
            int lastIndex = bottomCards.size() - 1;
            CardNode c1 = bottomCards.get(lastIndex);
            CardNode c2 = bottomCards.get(lastIndex-1);
            CardNode c3 = bottomCards.get(lastIndex-2);

            if (c1.getValue() == c2.getValue() && c2.getValue() == c3.getValue()) {
                // 移除这3张卡片
                remove(c1); remove(c2); remove(c3);
                bottomCards.remove(c1); bottomCards.remove(c2); bottomCards.remove(c3);
                repaint();
            }
        }
    }
}