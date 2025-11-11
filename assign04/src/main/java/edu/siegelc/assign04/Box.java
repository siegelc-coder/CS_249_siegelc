package edu.siegelc.assign04;

public class Box {
    //  Define Variables
    private final int startRow;
    private final int startCol;
    private final int endRow;
    private final int endCol;
    private final boolean filled;
    private final char drawChar;

    public Box(int sr, int sc, int er, int ec, boolean filled, char drawChar) {
        //  Set Up Variables
        this.startRow = sr;
        this.startCol = sc;
        this.endRow = er;
        this.endCol = ec;
        this.filled = filled;
        this.drawChar = drawChar;
    }

    public String toString() {
        // Combine Variables into String
        if (filled) {
            return "Filled Box from (" + startRow + "," + startCol + ") to (" + endRow + "," + endCol + ") with char '" + drawChar + "'";
        } else {
            return "Box from (" + startRow + "," + startCol + ") to (" + endRow + "," + endCol + ") with char '" + drawChar + "'";
        }
    }

    public void draw(GameBoard s) {
        // Repeat Until GameBoard Complete
        for (int r = startRow; r <= endRow; r++) {
            for (int c = startCol; c <= endCol; c++) {
                if (filled ||
                        r == startRow || r == endRow ||
                        c == startCol || c == endCol) {
                    s.setPos(r, c, drawChar);
                }
            }
        }
    }
}

