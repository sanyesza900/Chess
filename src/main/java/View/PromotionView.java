package View;

import Misctools.ColorLocal;
import Model.PromotionSet;

import javax.swing.*;
import java.awt.*;

public class PromotionView extends JDialog {
    private JButton[] promotionboard = new JButton[4];
    private JButton location;
    private PromotionSet promotionset;

    public PromotionView(JButton l, JFrame boardview) {
        super(boardview, true);
        location = l;
    }

    public void createPromotionView(ColorLocal c) {
        setTitle("Promotion");
        setSize(320, 80);
        setLocationRelativeTo(location);

        JPanel promotionview = new JPanel(new GridLayout(1, 4));
        promotionset = new PromotionSet(c);
        Font pieceFont = new Font("Serif", Font.PLAIN, 64);

        for (int i = 0; i < 4; i++) {
            JButton button = new JButton();
            button.setFont(pieceFont);
            button.setBackground(new Color(240, 217, 181));
            button.setFocusPainted(false);
            button.setMargin(new Insets(0, 0, 0, 0));

            String utfv = promotionset.getPromotionorder().get(i).getUtf().value();
            button.setText(utfv);

            button.setActionCommand(String.valueOf(i));
            promotionboard[i] = button;
            promotionview.add(button);
        }

        add(promotionview);
        setUndecorated(true);
        setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
    }

    public JButton[] getPromotionboard()     {
        return promotionboard;
    }

    public PromotionSet getPromotionset() {
        return promotionset;
    }
}