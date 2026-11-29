package Controller;

import Model.Board;
import Model.Pieces.Piece;
import Model.Space;
import View.BoardView;
import View.SetSpacesToDefault;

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