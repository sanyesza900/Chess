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

    private ArrayList<Piece> findCheckingPieces() {
        ArrayList<Piece> attackers = new ArrayList<>();
        Set enemypieces = (king.getColor() == ColorLocal.WHITE)
                ? board.getSetBlack()
                : board.getSetWhite();

        ArrayList<Piece> allpiece = new ArrayList<>();
        allpiece.addAll(enemypieces.Backrow);
        allpiece.addAll(enemypieces.Frontrow);

        for (Piece p : allpiece) {
            ArrayList<Space> enemyattacklist = p.attackList(p.canMoveTo(board.getBoard()));
            for (Space s : enemyattacklist) {
                if (king.getPos() == s) {
                    attackers.add(p);
                }
            }
        }

        return attackers;
    }

    public boolean check() {
        piecesgivingcheck = findCheckingPieces();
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

    public ArrayList<Space> getLegalCastleSpaces() {
        ArrayList<Space> legalCastles = new ArrayList<>();
        if (king.getHasmoved() || !piecesgivingcheck.isEmpty()) {
            return legalCastles;
        }

        Set friendlySet = (king.getColor() == ColorLocal.WHITE)
                ? board.getSetWhite()
                : board.getSetBlack();

        int kingId = king.getPos().getId();
        for (Space target : king.castle(friendlySet, board.getBoard())) {
            int step = (target.getId() > kingId) ? 1 : -1;
            Space middleSpace = board.returnSpaceById(kingId + step);

            if (isMoveLegal(king, middleSpace) && isMoveLegal(king, target)) {
                legalCastles.add(target);
            }
        }

        return legalCastles;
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