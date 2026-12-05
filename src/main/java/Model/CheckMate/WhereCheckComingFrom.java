package Model.CheckMate;

import Model.Board;
import Model.Pieces.King;
import Model.Space;

import java.util.ArrayList;
import java.util.HashMap;

public class WhereCheckComingFrom {
    private King king;
    private Board MainBoard;

    public WhereCheckComingFrom(King k, Board b) {
        king = k;
        MainBoard = b;
    }

    public ArrayList<Space> isbishop() {
        boolean foundcheck = false;
        ArrayList<Space> movelist = new ArrayList<>();
        HashMap<Integer, Space> board = MainBoard.getBoard();

        int id = king.getPos().getId();
        //Jobbrafel
        if (id % 8 != 0) {
            for (int i = 1; i < 8; i++) {
                int nid = id - 7 * i;
                Space ns = board.get(nid);
                if (ns == null) {
                    break;
                }

                if (!ns.getIsOccupied()) {
                    movelist.add(ns);
                } else if (!king.occupiedFriendly(ns)) {
                    break;
                } else {
                    foundcheck = true;
                    movelist.add(ns);
                    break;
                }

                if (nid % 8 == 0) {
                    break;
                }
            }
        }
        if (foundcheck) { return  movelist;}
        movelist.clear();

        //jobbra le
        if (id % 8 != 0) {
            for (int i = 1; i < 8; i++) {
                int nid = id + 9 * i;
                Space ns = board.get(nid);
                if (ns == null) {
                    break;
                }

                if (!ns.getIsOccupied()) {
                    movelist.add(ns);
                } else if (!king.occupiedFriendly(ns)) {
                    break;
                } else {
                    foundcheck = true;
                    movelist.add(ns);
                    break;
                }

                if (nid % 8 == 0) {
                    break;
                }
            }
        }
        if (foundcheck) { return  movelist;}
        movelist.clear();

        //balre le
        if (id % 8 != 1) {
            for (int i = 1; i < 8; i++) {
                int nid = id + 7 * i;
                Space ns = board.get(nid);
                if (ns == null) {
                    break;
                }

                if (!ns.getIsOccupied()) {
                    movelist.add(ns);
                } else if (!king.occupiedFriendly(ns)) {
                    break;
                } else {
                    foundcheck = true;
                    movelist.add(ns);
                    break;
                }

                if (nid % 8 == 1) {
                    break;
                }
            }
        }
        if (foundcheck) { return  movelist;}
        movelist.clear();

        //balra fel
        if (id % 8 != 1) {
            for (int i = 1; i < 8; i++) {
                int nid = id - 9 * i;
                Space ns = board.get(nid);
                if (ns == null) {
                    break;
                }

                if (!ns.getIsOccupied()) {
                    movelist.add(ns);
                } else if (!king.occupiedFriendly(ns)) {
                    break;
                } else {
                    foundcheck = true;
                    movelist.add(ns);
                    break;
                }

                if (nid % 8 == 1) {
                    break;
                }
            }
        }
        if (foundcheck) { return  movelist;}
        movelist.clear();

        return movelist;
    }

    public ArrayList<Space> isrook() {
        boolean foundcheck = false;

        int id = king.getPos().getId();
        ArrayList<Space> movelist = new ArrayList<>();
        HashMap<Integer, Space> board = MainBoard.getBoard();

        for (int i = 1; i < 8; i++) {
            int fid = id - 8 * i;
            Space fs = board.get(fid);
            if (fs == null) {
                break;
            }

            if (!fs.getIsOccupied()) {
                movelist.add(fs);
            } else if (!king.occupiedFriendly(fs)) {
                break;
            } else if (king.occupiedFriendly(fs)) {
                foundcheck = true;
                movelist.add(fs);
                break;
            }
        }
        if (foundcheck) {
            return movelist;
        }
        movelist.clear();

        for (int i = 1; i < 8; i++) {
            int fid = id + 8 * i;
            Space fs = board.get(fid);
            if (fs == null) {
                break;
            }

            if (!fs.getIsOccupied()) {
                movelist.add(fs);
            } else if (!king.occupiedFriendly(fs)) {
                break;
            } else if (king.occupiedFriendly(fs)) {
                foundcheck = true;
                movelist.add(fs);
                break;
            }
        }
        if (foundcheck) {
            return movelist;
        }
        movelist.clear();

        if (id % 8 != 0) {
            for (int i = 1; i < 8; i++) {
                int fid = id + i;
                Space fs = board.get(fid);
                if (fs == null) {
                    break;
                }

                if (!fs.getIsOccupied()) {
                    movelist.add(fs);
                } else if (!king.occupiedFriendly(fs)) {
                    break;
                } else if (king.occupiedFriendly(fs)) {
                    foundcheck = true;
                    movelist.add(fs);
                    break;
                }
            }
        }
        if (foundcheck) {
            return movelist;
        }
        movelist.clear();

        if (id % 8 != 1) {
            for (int i = 1; i < 8; i++) {
                int fid = id - i;
                Space fs = board.get(fid);
                if (fs == null) {
                    break;
                }

                if (!fs.getIsOccupied()) {
                    movelist.add(fs);
                } else if (!king.occupiedFriendly(fs)) {
                    break;
                } else if (king.occupiedFriendly(fs)) {
                    foundcheck = true;
                    movelist.add(fs);
                    break;
                }
            }
            if (foundcheck) {
                return movelist;
            }
            movelist.clear();

        }
        return movelist;
    }

    public ArrayList<Space> isqueen() {
        ArrayList<Space> movelist;

        movelist = isbishop();
        if (movelist.isEmpty()) {
            movelist = isrook();
        }

        return movelist;
    }

}