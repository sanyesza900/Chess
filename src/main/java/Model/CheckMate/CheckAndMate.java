package Model.CheckMate;

import Misctools.ColorLocal;
import Model.Board;
import Model.Pieces.*;
import Model.Set;
import Model.Space;

import java.util.ArrayList;

public class CheckAndMate {
    private Board board;
    private King king;
    private ArrayList<Piece> piecesgivingcheck = new ArrayList<>();

    public CheckAndMate(King k, Board b) {
        board = b;
        king = k;
    }

    public boolean check() {
        piecesgivingcheck.clear();
        ArrayList<Space> enemyattacklist = new ArrayList<>();
        Set enemypieces;
        ArrayList<Piece> allpiece = new ArrayList<>();

        if (king.getColor() == ColorLocal.WHITE) {
            enemypieces = board.getSetBlack();
        }
        else {
            enemypieces = board.getSetWhite();
        }

        allpiece.addAll(enemypieces.Backrow);
        allpiece.addAll(enemypieces.Frontrow);

        for (Piece p : allpiece) {
            enemyattacklist.addAll(p.attackList(p.canMoveTo(board.getBoard())));
            for (Space s : enemyattacklist) {
                if (king.getPos() == s) {
                    piecesgivingcheck.add(p);
                }
            }
            enemyattacklist.clear();
        }

        return !piecesgivingcheck.isEmpty();
    }

    public boolean isMoveLegal(Piece piece, Space moveTo) {
        Space oldspace = piece.getPos();
        if (oldspace == moveTo) {
            return false;
        }

        if (moveTo.getIsOccupied()) {
            Piece oldpiece = board.findPieceBySpaceId(moveTo.getId());
            if (oldpiece == null || oldpiece.getColor() == piece.getColor()) {
                return false;
            }
            board.removePieceFromSet(oldpiece);
            oldspace.setIsOccupied();
            oldspace.setOccupiedPieceColor(null);
            piece.setPos(moveTo);
            moveTo.setOccupiedPieceColor(piece.getColor());

            boolean inCheck = check();
            oldspace.setIsOccupied();
            oldspace.setOccupiedPieceColor(piece.getColor());
            piece.setPos(oldspace);
            board.addPieceToSet(oldpiece);
            moveTo.setOccupiedPieceColor(oldpiece.getColor());
            return !inCheck;
        }

        else {
            piece.setPos(moveTo);
            oldspace.setIsOccupied();
            oldspace.setOccupiedPieceColor(null);
            moveTo.setIsOccupied();
            moveTo.setOccupiedPieceColor(piece.getColor());

            boolean inCheck = check();
            oldspace.setIsOccupied();
            oldspace.setOccupiedPieceColor(piece.getColor());
            moveTo.setIsOccupied();
            moveTo.setOccupiedPieceColor(null);
            piece.setPos(oldspace);
            return !inCheck;
        }
    }

    public boolean hasAnyLegalMove() {
        Set friendlyPieces = (king.getColor() == ColorLocal.WHITE)
                ? board.getSetWhite()
                : board.getSetBlack();

        ArrayList<Piece> allFriendly = new ArrayList<>();
        allFriendly.addAll(friendlyPieces.Backrow);
        allFriendly.addAll(friendlyPieces.Frontrow);

        for (Piece p : allFriendly) {
            ArrayList<Space> moveList = p.canMoveTo(board.getBoard());
            for (Space s : moveList) {
                if (isMoveLegal(p, s)) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean mate() {
        return check() && !hasAnyLegalMove();
    }

    public boolean stalemate() {
        return !check() && !hasAnyLegalMove();
    }

    public ArrayList<Piece> getPiecesgivingcheck() {
        return piecesgivingcheck;
    }

}