import javax.swing.*;
import java.awt.*;

public class CardNode extends JLabel{

    private int type;
    private  int level;
    private int xIndex;
    private int yIndex;
    public CardNode(String text)
    {
        super(text);
        this.type = Integer.parseInt(text);
        setBorder(BorderFactory.createLineBorder(Color.BLACK));
        setOpaque(true);
        setBackground(Color.WHITE);
        setBounds(0,0,50,50);
    }
    public int getValue() {return type;}

}
