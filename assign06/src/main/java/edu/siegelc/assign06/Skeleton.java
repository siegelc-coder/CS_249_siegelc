package edu.siegelc.assign06;

import edu.siegelc.assign04.GameBoard;  // <-- change 'sitnet' to YOUR SITNET ID

public class Skeleton extends Creature {

    public Skeleton() {
        super();
    }

    public Skeleton(int row, int col) {
        super(row, col);
    }

    public String toString() {
        return "Skeleton at " + getRow() + "," + getCol();
    }

    public void draw(GameBoard map) {
        map.setPos(getRow(), getCol(), 'S');
    }
}

