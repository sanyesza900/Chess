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
        for (int i = 1; i < 8; i++) {
            int nid = id - 7 * i;
            Space ns = board.get(nid);
            if (nid % 8 == 1) {
                break;
            }

            if (ns != null && !ns.getIsOccupied()) {
                movelist.add(ns);
            }
            else if (ns != null && !king.occupiedFriendly(ns)) {
                break;
            }
            else if (ns != null && king.occupiedFriendly(ns)) {
                foundcheck = true;
                movelist.add(ns);
                break;
            }
        }
        if (foundcheck) {
            return  movelist;
        }
        else {
            movelist.clear();
        }

        //jobbra le
        for (int i = 1; i < 8; i++) {
            int nid = id + 9 * i;
            Space ns = board.get(nid);
            if (nid % 8 == 1) {
                break;
            }

            if (ns != null && !ns.getIsOccupied()) {
                movelist.add(ns);
            }
            else if (ns != null && !king.occupiedFriendly(ns)) {
                break;
            }
            else if (ns != null && king.occupiedFriendly(ns)) {
                foundcheck = true;
                movelist.add(ns);
                break;
            }
        }
        if (foundcheck) {
            return  movelist;
        }
        else {
            movelist.clear();
        }

        //balre le
        for (int i = 1; i < 8; i++) {
            int nid = id + 7 * i;
            Space ns = board.get(nid);
            if (nid % 8 == 0) {
                break;
            }

            if (ns != null && !ns.getIsOccupied()) {
                movelist.add(ns);
            }
            else if (ns != null && !king.occupiedFriendly(ns)) {
                break;
            }
            else if (ns != null && king.occupiedFriendly(ns)) {
                foundcheck = true;
                movelist.add(ns);
                break;
            }
        }
        if (foundcheck) {
            return  movelist;
        }
        else {
            movelist.clear();
        }

        //balra fel
        for (int i = 1; i < 8; i++) {
            int nid = id - 9 * i;
            Space ns = board.get(nid);
            if (nid % 8 == 0) {
                break;
            }

            if (ns != null && !ns.getIsOccupied()) {
                movelist.add(ns);
            }
            else if (ns != null && !king.occupiedFriendly(ns)) {
                break;
            }
            else if (ns != null && king.occupiedFriendly(ns)) {
                foundcheck = true;
                movelist.add(ns);
                break;
            }
        }
        if (foundcheck) {
            return  movelist;
        }
        else {
            movelist.clear();
        }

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
            if (fs != null && !fs.getIsOccupied()) {
                movelist.add(fs);
            }
            else if (fs != null && !king.occupiedFriendly(fs)) {
                break;
            }
            else if (fs != null && king.occupiedFriendly(fs)) {
                foundcheck = true;
                movelist.add(fs);
                break;
            }
        }
        if (foundcheck) {
            return  movelist;
        }
        else {
            movelist.clear();
        }


        for (int i = 1; i < 8; i++) {
            int bid = id + 8 * i;
            Space fs = board.get(bid);
            if (fs != null && !fs.getIsOccupied()) {
                movelist.add(fs);
            }
            else if (fs != null && !king.occupiedFriendly(fs)) {
                break;
            }
            else if (fs != null && king.occupiedFriendly(fs)) {
                foundcheck = true;
                movelist.add(fs);
                break;
            }
        }

        if (foundcheck) {
            return  movelist;
        }
        else {
            movelist.clear();
        }

        for (int i = 1; i < 8; i++) {
            int rid = id + i;
            Space fs = board.get(rid);
            if (rid % 8 == 1) {
                break;
            }

            if (fs != null && !fs.getIsOccupied()) {
                movelist.add(fs);
            }
            else if (fs != null && !king.occupiedFriendly(fs)) {
                break;
            }
            else if (fs != null && king.occupiedFriendly(fs)) {
                foundcheck = true;
                movelist.add(fs);
                break;
            }
        }

        if (foundcheck) {
            return  movelist;
        }
        else {
            movelist.clear();
        }

        for (int i = 1; i < 8; i++) {
            int rid = id - i;
            Space fs = board.get(rid);
            if (rid % 8 == 0) {
                break;
            }

            if (fs != null && !fs.getIsOccupied()) {
                movelist.add(fs);
            }
            else if (fs != null && !king.occupiedFriendly(fs)) {
                break;
            }
            else if (fs != null && king.occupiedFriendly(fs)) {
                foundcheck = true;
                movelist.add(fs);
                break;
            }
        }
        if (foundcheck) {
            return  movelist;
        }
        else {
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