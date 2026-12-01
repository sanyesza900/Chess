package Controller.GameControls;

import Controller.PromotionControls.PromotionController;
import Controller.SpaceControls.HightLightSpaceController;
import Controller.SpaceControls.MoveController;
import Model.Board;
import Model.Pieces.Pawn;
import Model.Pieces.Piece;
import Model.Space;
import View.BoardView;
import View.PromotionView;
import View.SetSpacesToDefault;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BoardController implements ActionListener {
    private final Board board;
    private final BoardView graphicalboard;
    private Piece SelectedPiece = null;

    public BoardController(Board b, BoardView gb) {
        board = b;
        graphicalboard = gb;
    }

    public void actionPerformed(ActionEvent e) {
        SetSpacesToDefault toDefault = new SetSpacesToDefault(graphicalboard.getGraphicalBoard());
        toDefault.defaultColor(board);

        Space space = board.returnSpaceById(Integer.parseInt(e.getActionCommand()));

        if (SelectedPiece == null && space.getIsOccupied()) {
            HightLightSpaceController highlightc = new HightLightSpaceController(space, graphicalboard.getGraphicalBoard());
            highlightc.highLight(board);
            SelectedPiece = board.findPieceBySpaceId(space.getId());
        }
        else if (SelectedPiece != null) {
            MoveController mvc = new MoveController(graphicalboard.getGraphicalBoard(), SelectedPiece);
            mvc.pieceMove(space, board);
            if (SelectedPiece.getClass() == Pawn.class) {
                Pawn pawn = (Pawn) SelectedPiece;
                if (pawn.canPromote()) {
                    PromotionController promotioncontroller = new PromotionController(pawn, (JButton) e.getSource());
                    promotioncontroller.promote(board, graphicalboard);
                }
            }
            SelectedPiece = null;
        }
    }

    public Board getBoard() {
        return board;
    }

    public BoardView getGraphicalboard() {
        return graphicalboard;
    }
}