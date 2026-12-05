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
    private ArrayList<Space> checklineofsight = new ArrayList<>();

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

    public boolean checkforcheckintercept() {
        if (!check()) {
            return true;
        }
        WhereCheckComingFrom whereCheckComingFrom = new WhereCheckComingFrom(king, board);
        Set friendlypieces;
        ArrayList<Space> friendlymovelists = new ArrayList<>();
        if (piecesgivingcheck.size() >= 2) {
            return false;
        }

        for (Piece p : piecesgivingcheck) {
            if (p.getClass() == Bishop.class) {
                checklineofsight.addAll(whereCheckComingFrom.isbishop());
                checklineofsight.add(p.getPos());
            }
            else if (p.getClass() == Rook.class) {
                checklineofsight.addAll(whereCheckComingFrom.isrook());
                checklineofsight.add(p.getPos());
            }
            else if (p.getClass() == Queen.class) {
                checklineofsight.addAll(whereCheckComingFrom.isqueen());
                checklineofsight.add(p.getPos());
            }
            else if (p.getClass() == Knight.class || p.getClass() == Pawn.class) {
                checklineofsight.add(p.getPos());
            }
        }

        if (king.getColor() == ColorLocal.BLACK) {
            friendlypieces = board.getSetBlack();
        }
        else {
            friendlypieces = board.getSetWhite();
        }

        for (Piece p : friendlypieces.Backrow) {
            friendlymovelists.addAll(p.canMoveTo(board.getBoard()));
        }
        for (Piece p : friendlypieces.Frontrow) {
            friendlymovelists.addAll(p.canMoveTo(board.getBoard()));
        }

        for (Space s : checklineofsight) {
            if (friendlymovelists.contains(s)) {
                return true;
            }
        }

        return false;
    }

    public boolean mate() {
        return check() && king.checkforkingmove(board).isEmpty() && !checkforcheckintercept();
    }

    public ArrayList<Piece> getPiecesgivingcheck() {
        return piecesgivingcheck;
    }

    public ArrayList<Space> getChecklineofsight() {
        return checklineofsight;
    }

    public King getKing() {
        return king;
    }

}