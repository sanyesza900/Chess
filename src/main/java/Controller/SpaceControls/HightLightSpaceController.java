package Controller.SpaceControls;

import Model.Board;
import Model.Pieces.King;
import Model.Pieces.Piece;
import Model.Space;
import View.HighLightSpace;

import javax.swing.*;
import java.util.ArrayList;

public class HightLightSpaceController {
    private Space space;
    private JButton[][] graphicalBoard;

    public HightLightSpaceController(Space s, JButton[][] gb) {
        space = s;
        graphicalBoard = gb;
    }

    public void highLight(Board board) {
        if (space.getIsOccupied()) {
            Piece piece = board.findPieceBySpaceId(space.getId());
            if (piece == null) {
                return;
            }

            ArrayList<Space> moveList = piece.canMoveTo(board.getBoard());
            ArrayList<Space> attackList = piece.attackList(moveList);

            CheckController checkController = new CheckController(board, piece.getColor());
            moveList.removeIf(s -> !checkController.ifcheckedmovecancelcheck(piece, s));
            attackList.removeIf(s -> !checkController.ifcheckedmovecancelcheck(piece, s));

            if (piece.getClass() == King.class) {
                moveList.addAll(checkController.getLegalCastleSpaces());
            }

            HighLightSpace highlight = new HighLightSpace(piece, board);
            highlight.highLightMoveAndAttackSpaces(graphicalBoard, moveList, attackList);
        }
    }
}