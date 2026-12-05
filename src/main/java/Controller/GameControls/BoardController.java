package Controller.GameControls;

import Controller.PromotionControls.PromotionController;
import Controller.SpaceControls.CheckController;
import Controller.SpaceControls.HightLightSpaceController;
import Controller.SpaceControls.MoveController;
import Misctools.ColorLocal;
import Model.Board;
import Model.CheckMate.CheckAndMate;
import Model.Pieces.King;
import Model.Pieces.Pawn;
import Model.Pieces.Piece;
import Model.Set;
import Model.Space;
import View.BoardView;
import View.CheckView;
import View.SetSpacesToDefault;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BoardController implements ActionListener {
    private final Board board;
    private final BoardView graphicalboard;

    private Piece SelectedPiece = null;
    private ColorLocal whoisnext = ColorLocal.WHITE;
    private boolean mated;

    public BoardController(Board b, BoardView gb) {
        board = b;
        graphicalboard = gb;
    }

    public void actionPerformed(ActionEvent e) {
        if (mated) {
            return;
        }
        SetSpacesToDefault toDefault = new SetSpacesToDefault(graphicalboard.getGraphicalBoard());
        toDefault.defaultColor(board);

        Space space = board.returnSpaceById(Integer.parseInt(e.getActionCommand()));
        Piece clickedpiece = space.getIsOccupied() ? board.findPieceBySpaceId(space.getId()) : null;
        CheckController checkController = new CheckController(board, whoisnext);

        if (SelectedPiece != null && clickedpiece == SelectedPiece) {
            SelectedPiece = null;
            checkController.checkcontroll(graphicalboard.getGraphicalBoard());
            return;
        }

        if (clickedpiece != null && clickedpiece.getColor() == whoisnext) {
            checkController.checkcontroll(graphicalboard.getGraphicalBoard());
            HightLightSpaceController highlightc = new HightLightSpaceController(space, graphicalboard.getGraphicalBoard());
            highlightc.highLight(board);
            SelectedPiece = clickedpiece;
            return;
        }

        if (SelectedPiece != null) {
            if (checkController.ifcheckedmovecancelcheck(SelectedPiece, space)) {
                MoveController mvc = new MoveController(graphicalboard.getGraphicalBoard(), SelectedPiece);
                if (mvc.pieceMove(space, board)) {
                    whoisnext = whoisnext.opposite();

                    if (SelectedPiece.getClass() == Pawn.class) {
                        Pawn pawn = (Pawn) SelectedPiece;
                        if (pawn.canPromote()) {
                            PromotionController promotioncontroller = new PromotionController(pawn, (JButton) e.getSource());
                            promotioncontroller.promote(board, graphicalboard);
                        }
                    }
                }
            }

            SelectedPiece = null;

            CheckController checkformateorcheck = new CheckController(board, whoisnext);
            checkformateorcheck.checkcontroll(graphicalboard.getGraphicalBoard());
            mated = checkformateorcheck.mated();
        }

        checkController.checkcontroll(graphicalboard.getGraphicalBoard());
    }

    public Board getBoard() {
        return board;
    }

    public BoardView getGraphicalboard() {
        return graphicalboard;
    }
}