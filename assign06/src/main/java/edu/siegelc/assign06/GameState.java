package edu.siegelc.assign06;

import edu.siegelc.assign04.GameBoard;  // <-- Import the correct GameBoard
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GameState implements Loadable {

    public static final int ROWS = 12;
    public static final int COLS = 30;

    private GameBoard baseMap = new GameBoard(ROWS, COLS, '.');
    private List<Loadable> objects = new ArrayList<>();

    @Override
    public void load(Scanner input) throws GameFileException {
        objects.clear();
        baseMap.clear();  // Reset the board

        int numLines;
        //try {
            numLines = input.nextInt();
        //} catch (Exception e) {
        //    throw new GameFileException("Error reading number of lines", e);
        //}

        for (int i = 0; i < numLines; i++) {
            String typeName = input.next();
            Loadable m = createLoadable(typeName); // Throws GameFileException for unknown type
            m.load(input); // Let load() throw GameFileException naturally
            objects.add(m);

            if (m instanceof Drawable) {
                ((Drawable) m).draw(baseMap);
            }
        }
    }


    public Loadable createLoadable(String type) throws GameFileException {
        switch (type) {
            case "Skeleton": return new Skeleton();
            case "Rat": return new Rat();
            case "Item": return new Item();
            case "Tome": return new Tome();
            default: throw new GameFileException("Unknown type: " + type);
        }
    }

    public void save(String filename) throws GameFileException {
        try (PrintWriter writer = new PrintWriter(filename)) {
            writer.print(this.toString());
        } catch (FileNotFoundException e) {
            throw new GameFileException("Failed to save file!", e);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MAP:\n");
        sb.append(baseMap.getBoardString()).append("\n");

        sb.append("CREATURES:\n");
        for (Loadable obj : objects) {
            if (obj instanceof Creature) {
                sb.append("* ").append(obj.toString()).append("\n");
            }
        }

        sb.append("INVENTORY:\n");
        for (Loadable obj : objects) {
            if (obj instanceof Item) {
                sb.append("* ").append(obj.toString()).append("\n");
            }
        }

        return sb.toString();
    }

    // Optional getter if needed
    public GameBoard getBoard() {
        return baseMap;
    }

}


