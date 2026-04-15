import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class NumCardsUtil {
    public static List<CardNode>    allCards = new ArrayList<>();
    public static String hardLevel = "Simple";  // 只用简单难度

    public static void initCards() {
        Random r = new Random();
        // 只生成30张测试卡片（1-3的数字）
        for (int i = 0; i < 30; i++) {
            int num = r.nextInt(3) + 1;  // 1-3
            CardNode card = new CardNode(String.valueOf(num));
            allCards.add(card);
        }
    }

    public static List<CardNode> getCards() {
        return allCards;
    }
}