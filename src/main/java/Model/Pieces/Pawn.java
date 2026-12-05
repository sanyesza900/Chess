package Model.Pieces;

import Misctools.ColorLocal;
import Misctools.PieceUTF;
import Model.Space;

import java.util.ArrayList;
import java.util.HashMap;

public class Pawn extends Piece {

    public Pawn(ColorLocal color) {
        super(color);
        if (color == ColorLocal.WHITE) {
            utf = PieceUTF.WPAWN;
        }
        else {
            utf = PieceUTF.BPAWN;
        }
    }


    //Calculates where a Pawn can move
    //Checks if pawn can attack, if it can that piece space is added to the movelist
    //Does it for both colors
    @Override
    public ArrayList<Space> canMoveTo(HashMap<Integer, Space> board) {
        ArrayList<Space> movelist = new ArrayList<>();
        int currentId = getPos().getId();
        int step = (color == ColorLocal.BLACK) ? 8 : -8;
        int nid = currentId + step;

        Space forwardOne = board.get(nid);
        if (forwardOne == null) {
            return movelist;
        }

        int maxSteps = Hasmoved ? 1 : 2;
        for (int i = 0; i < maxSteps; i++) {
            Space nextSpace = board.get(nid + step * i);
            if (nextSpace != null && !nextSpace.getIsOccupied()) {
                movelist.add(nextSpace);
            } else {
                break;
            }
        }

        if (currentId % 8 != 1) {
            Space leftAttack = board.get(nid - 1);
            if (leftAttack != null && leftAttack.getIsOccupied() && occupiedFriendly(leftAttack)) {
                movelist.add(leftAttack);
            }
        }

        if (currentId % 8 != 0) {
            Space rightAttack = board.get(nid + 1);
            if (rightAttack != null && rightAttack.getIsOccupied() && occupiedFriendly(rightAttack)) {
                movelist.add(rightAttack);
            }
        }

        return movelist;
    }

    public boolean canPromote() {
        if (getColor() == ColorLocal.BLACK) {
            return 57 <= getPos().getId() && getPos().getId() <= 64;
        }
        else {
            return 1 <= getPos().getId() && getPos().getId() <= 8;
        }
    }


}