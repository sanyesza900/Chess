package Model.CheckMate;

import Misctools.ColorLocal;
import Model.Board;
import Model.Pieces.*;
import Model.Set;
import Model.Space;

import java.util.ArrayList;

public class CheckAndMate {
    private boolean isincheck;
    private Board board;
    private King king;
    private ArrayList<Piece> piecesgivingcheck;

    public CheckAndMate(King k, Board b) {
        board = b;
        king = k;
    }

    public ArrayList<Space> checkforkingmove() {
        ArrayList<Space> kingmovelist = king.canMoveTo(board.getBoard());
        ArrayList<Space> enemymovelists = new ArrayList<>();
        Set enemypieces;

        if (king.getColor() == ColorLocal.WHITE) {
            enemypieces = board.getSetBlack();
        }
        else {
            enemypieces = board.getSetWhite();
        }

        for (Piece p : enemypieces.Backrow) {
            enemymovelists.addAll(p.canMoveTo(board.getBoard()));
        }
        for (Piece p : enemypieces.Frontrow) {
            enemymovelists.addAll(p.canMoveTo(board.getBoard()));
        }

        for (Space s : enemymovelists) {
            kingmovelist.remove(s);
        }

        return kingmovelist;
    }

    public void check() {
        ArrayList<Space> enemyattacklist = new ArrayList<>();
        Set enemypieces;

        if (king.getColor() == ColorLocal.WHITE) {
            enemypieces = board.getSetBlack();
        }
        else {
            enemypieces = board.getSetWhite();
        }

        for (Piece p : enemypieces.Backrow) {
            enemyattacklist.addAll(p.attackList(p.canMoveTo(board.getBoard())));
            for (Space s : enemyattacklist) {
                if (king.getPos() == s) {
                    isincheck = true;
                    piecesgivingcheck.add(p);
                }
            }
        }
        for (Piece p : enemypieces.Frontrow) {
            for (Space s : enemyattacklist) {
                if (king.getPos() == s) {
                    isincheck = true;
                    piecesgivingcheck.add(p);
                }
            }
        }

        isincheck = false;
    }

    public boolean checkforcheckintercept() {
        if (!isincheck) {
            return true;
        }
        WhereCheckComingFrom whereCheckComingFrom = new WhereCheckComingFrom(king, board);
        Set friendlypieces;
        ArrayList<Space> friendlymovelists = new ArrayList<>();
        ArrayList<Space> checklineofsight = new ArrayList<>();
        if (piecesgivingcheck.size() >= 2) {
            return false;
        }

        for (Piece p : piecesgivingcheck) {
            if (p.getClass() == Bishop.class) {
                checklineofsight = whereCheckComingFrom.isbishop();
            }
            else if (p.getClass() == Rook.class) {
                checklineofsight = whereCheckComingFrom.isrook();
            }
            else if (p.getClass() == Queen.class) {
                checklineofsight = whereCheckComingFrom.isqueen();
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
        if (isincheck && checkforkingmove().isEmpty() && !checkforcheckintercept()) {
            return true;
        }

        return false;
    }

    public ArrayList<Piece> getPiecesgivingcheck() {
        return piecesgivingcheck;
    }


}