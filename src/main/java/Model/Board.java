package Model;
import Misctools.ColorLocal;
import Model.Pieces.*;

import java.util.HashMap;

public class Board {
    protected HashMap<Integer, Space> board = new HashMap<>();
    protected Set white = new Set(ColorLocal.WHITE);
    protected Set black = new Set(ColorLocal.BLACK);

    //Constructor for all new tables
    //sets the spaces and pieces on the table
    public Board() {
        int id = 1;
        ColorLocal color = ColorLocal.WHITE;
        for (int row = 8; row >= 1; row--) {
            int order = 0;
            color = color.opposite();

            for (int collumn = 0; collumn < 8; collumn++) {
                color = color.opposite();

                Space ns = new Space(collumn, 8-row, color, id);
                board.put(id, ns);
                id++;

                switch(row) {
                    case 1 -> {
                        ns.setIsOccupied();
                        ns.setOccupiedPieceColor(white.getColor());
                        white.Backrow.get(order).setPos(ns);
                    }
                    case 2 -> {
                        ns.setIsOccupied();
                        ns.setOccupiedPieceColor(white.getColor());
                        white.Frontrow.get(order).setPos(ns);
                    }
                    case 7 -> {
                        ns.setIsOccupied();
                        ns.setOccupiedPieceColor(black.getColor());
                        black.Frontrow.get(order).setPos(ns);
                    }
                    case 8 -> {
                        ns.setIsOccupied();
                        ns.setOccupiedPieceColor(black.getColor());
                        black.Backrow.get(order).setPos(ns);
                    }
                }
                order++;
            }
        }
    }

    public Space returnSpaceById(int id) {
        return board.get(id);
    }

    public Piece findPieceBySpaceId(int id) {
        Space s = board.get(id);
        if (s.getIsOccupied() && s.getOccupiedPieceColor() == ColorLocal.WHITE) {
            for (Piece p : white.Backrow) {
                if (p.getPos() == s) {
                    return p;
                }
            }

            for (Piece p : white.Frontrow) {
                if (p.getPos() == s) {
                    return p;
                }
            }
        }
        else if (s.getIsOccupied() && s.getOccupiedPieceColor() == ColorLocal.BLACK) {
            for (Piece p : black.Backrow) {
                if (p.getPos() == s) {
                    return p;
                }
            }

            for (Piece p : black.Frontrow) {
                if (p.getPos() == s) {
                    return p;
                }
            }
        }

        return null;
    }

    public void removePieceFromSet(Piece p) {
        if (p.getColor() == ColorLocal.WHITE) {
            white.removePiece(p);
        }
        else {
            black.removePiece(p);
        }
    }

    public void addPieceToSet(Piece p) {
        if (p.getColor() == ColorLocal.WHITE) {
            white.addPiece(p);
        }
        else {
            black.addPiece(p);
        }
    }

    //for testing
    public void printBoard() {
        int line = 1;
        for (int i : board.keySet()) {
            System.out.print(i + " ");
            ///System.out.printf(board.get(i).getName());
            if (line == 8) {
                System.out.println();
                line = 0;
            }
            line++;
        }
        white.printSetWithSpaces();
        black.printSetWithSpaces();
    }

    public HashMap<Integer, Space> getBoard() {
        return board;
    }

    public Set getSetWhite() {
        return white;
    }

    public Set getSetBlack() {
        return black;
    }

}