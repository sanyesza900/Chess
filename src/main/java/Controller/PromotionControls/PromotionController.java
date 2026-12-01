package Controller.PromotionControls;

import Misctools.ColorLocal;
import Model.Board;
import Model.Pieces.Pawn;
import Model.Pieces.Piece;
import Model.Set;
import View.BoardView;
import View.PromotionView;

import javax.swing.*;

public class PromotionController {
    Pawn pawn;
    JButton currentbutton;

    public PromotionController(Pawn p, JButton cb) {
        pawn = p;
        currentbutton = cb;
    }

    public void promote(Board board, BoardView boardview) {
        PromotionView promotionview = new PromotionView(currentbutton, boardview);
        promotionview.createPromotionView(pawn.getColor());
        Set currentset = (pawn.getColor() == ColorLocal.WHITE)
                ? board.getSetWhite() : board.getSetBlack();


        PromotionViewController pvc = new PromotionViewController(pawn, currentset, currentbutton, promotionview);
        AddPromotionControllerToButtonAction addcontrol = new AddPromotionControllerToButtonAction(pvc);
        addcontrol.addAction(promotionview.getPromotionboard());

        promotionview.setVisible(true);
    }
}