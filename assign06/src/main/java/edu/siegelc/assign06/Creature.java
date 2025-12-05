package edu.siegelc.assign06;

import java.util.Scanner;
import edu.siegelc.assign04.GameBoard;

public abstract class Creature implements Loadable, Drawable {

    private int row = 0;
    private int col = 0;

    protected Creature() {
        this.row = 0;
        this.col = 0;
    }

    protected Creature(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public void load(Scanner input) throws GameFileException {
        try {
            row = input.nextInt();
            col = input.nextInt();
        } catch (Exception e) {
            row = 0;
            col = 0;
            throw new GameFileException("Error loading Creature", e);
        }
    }
}

