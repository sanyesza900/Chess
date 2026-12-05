
package Model.Pieces;

import Model.Board;
import Model.Set;
import Misctools.ColorLocal;
import Misctools.PieceUTF;
import Model.Space;

import java.util.ArrayList;
import java.util.HashMap;

public class King extends Piece {
    public King(ColorLocal color) {
        super(color);
        if (color == ColorLocal.WHITE) {
            utf = PieceUTF.WKING;
        }
        else {
            utf = PieceUTF.BKING;
        }
    }


    //Calculates where the king can move
    //returns a list of all possible Spaces
    //If the Space doesnt exist or is on the other side of the board, then it wont add that space to the list
    @Override
    public ArrayList<Space> canMoveTo(HashMap<Integer, Space> board) {
        ArrayList<Space> movelist = new ArrayList<>();
        int currentposid = getPos().getId();
        int d_diff = -1;
        if (pos.getId() % 8 == 0) {
            d_diff = 1;
        }
        if (pos.getId() % 8 == 1) {
            d_diff = 0;
        }

        for (int i = 0; i < 3; i++) {
            Space forw = board.get(currentposid-(7+i));
            Space backw = board.get(currentposid+(7+i));
            if (forw != null && (forw.getId() % 8) != d_diff && this.occupiedFriendly(forw)) {
                movelist.add(forw);
            }
            if (backw != null && (backw.getId() % 8) != d_diff && this.occupiedFriendly(backw)) {
                movelist.add(backw);
            }
        }

        Space left = board.get(currentposid-1);
        if(left != null && ((currentposid-1) % 8) != d_diff && this.occupiedFriendly(left)) {
            movelist.add(left);
        }

        Space right = board.get(currentposid+1);
        if (right!= null && ((currentposid+1) % 8) != d_diff && this.occupiedFriendly(right)) {
            movelist.add(right);
        }

        return movelist;
    }


    //Checks if the King can short or long castle, if so it gives back the Space it will move to when castling
    public ArrayList<Space> castle(Set pieceset, HashMap<Integer, Space> board) {
        ArrayList<Space> castleList = new ArrayList<>();
        if (this.Hasmoved) {
            return castleList;
        }

        int id = getPos().getId();
        // Jobbra
        boolean shortCastle = true;
        for (int i = 1; i < 3; i++) {
            Space s = board.get(id + i);
            if (s == null || s.getIsOccupied()) {
                shortCastle = false;
                break;
            }
        }
        if (shortCastle) {
            for (Piece p : pieceset.Backrow) {
                if (p.getClass() == Rook.class && p.getPos() == board.get(id + 3) && !p.Hasmoved) {
                    castleList.add(board.get(id + 2));
                }
            }
        }

        //Balra
        boolean longCastle = true;
        for (int i = 1; i < 4; i++) {
            Space s = board.get(id - i);
            if (s == null || s.getIsOccupied()) {
                longCastle = false;
                break;
            }
        }
        if (longCastle) {
            for (Piece p : pieceset.Backrow) {
                if (p.getClass() == Rook.class && p.getPos() == board.get(id - 4) && !p.Hasmoved) {
                    castleList.add(board.get(id - 2));
                }
            }
        }

        return castleList;
    }

}