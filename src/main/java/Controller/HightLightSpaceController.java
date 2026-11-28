package Controller;

import Model.Board;
import Model.Pieces.Piece;
import Model.Space;
import View.HighLightSpace;
import View.SetSpacesToDefault;

import javax.swing.*;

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
            HighLightSpace highlight = new HighLightSpace(piece, board);
            highlight.highLightMoveAndAttackSpaces(graphicalBoard);
        }
        else {
            SetSpacesToDefault setdefault = new SetSpacesToDefault(graphicalBoard);
            setdefault.defaultColor(board);
        }
    }
}