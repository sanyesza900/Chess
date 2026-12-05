package Controller.PromotionControls;

import Model.Pieces.Pawn;
import Model.Pieces.Piece;
import Model.PromotionSet;
import Model.Set;
import Model.Space;
import View.PromotionView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PromotionViewController implements ActionListener {
    Pawn pawn;
    JButton currentbutton;
    Set pawnColorSet;
    PromotionView promotionview;

    public PromotionViewController(Pawn p, Set pc, JButton cb, PromotionView pv) {
        pawn = p;
        pawnColorSet = pc;
        currentbutton = cb;
        promotionview = pv;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int order = Integer.parseInt(e.getActionCommand());
        PromotionSet pawnpromotionset = promotionview.getPromotionset();

        pawnColorSet.Frontrow.remove(pawn);
        Piece promotedpiece = pawnpromotionset.getPromotionorder().get(order);
        Space cs = pawn.getPos();

        promotedpiece.setPos(cs);
        promotedpiece.setHasmovedTrue();

        pawnColorSet.Backrow.add(promotedpiece);

        currentbutton.setText(promotedpiece.getUtf().value());

        promotionview.dispose();
    }
}