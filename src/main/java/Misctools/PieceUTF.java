package Misctools;


public enum PieceUTF {
    WBISHOP("\u2657"),
    BBISHOP("\u265D"),
    WKING("\u2654"),
    BKING("\u265A"),
    WKNIGHT("\u2658"),
    BKNIGHT("\u265E"),
    WPAWN("\u2659"),
    BPAWN("\u265F"),
    WQUEEN("\u2655"),
    BQUEEN("\u265B"),
    WROOK("\u2656"),
    BROOK("\u265C");

    private String text;

    PieceUTF(String code) {
        this.text = code;
    }

    public String value() {
        return text;
    }

}