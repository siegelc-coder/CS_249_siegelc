package edu.siegelc.assign04;

public class GameBoard {
    //  Define Variables
    private char[][] board;
    private char fillChar;
    private int rowCnt;
    private int colCnt;

    public GameBoard(int rowCnt, int colCnt, char fillChar) {
        //  Set Up Variables
        this.rowCnt = rowCnt;
        this.colCnt = colCnt;
        this.fillChar = fillChar;
        board = new char[rowCnt][colCnt];
        clear();
    }

    public void clear() {
        // Fill Row with Char
        for (int r = 0; r < rowCnt; r++) {
            for (int c = 0; c < colCnt; c++) {
                board[r][c] = fillChar;
            }
        }
    }

    //Return Rows
    public int getRowCnt() { return rowCnt; }
    public int getColCnt() { return colCnt; }
    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < rowCnt && col >= 0 && col < colCnt;
    }

    public char getPos(int row, int col) {
        if (isValidPosition(row, col)) {
            return board[row][col];
        }
        return ' ';
    }

    public boolean setPos(int row, int col, char c) {
        if (isValidPosition(row, col)) {
            board[row][col] = c;
            return true;
        }
        return false;
    }

    public String toString() {
        return rowCnt + " x " + colCnt + " GameBoard (default: " + fillChar + ")";
    }

    public String getBoardString() {
        // Combine Variables into String
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < rowCnt; r++) {
            for (int c = 0; c < colCnt; c++) {
                sb.append(board[r][c]);
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}


