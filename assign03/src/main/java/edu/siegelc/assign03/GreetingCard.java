// Initialization Stuff:
package edu.siegelc.assign03;

public class GreetingCard {
    private String[] lines;
    private char boundaryChar;
    private static final int WIDTH = 50;
    private static final int LINES_PER_CARD = 5;

    // Constructor
    public GreetingCard(String[] lines, char boundaryChar) {
        setLines(lines);
        this.boundaryChar = boundaryChar;
    }

    // Get Lines
    public char getBoundaryChar() {
        return boundaryChar;
    }

    public String getLines() {
        StringBuilder sb = new StringBuilder();
        for (String line : lines) {
            sb.append(line).append("\n");
        }
        return sb.toString();
    }

    // Set Variables
    public void setBoundaryChar(char boundaryChar) {
        this.boundaryChar = boundaryChar;
    }

    public void setLines(String[] lines) {
        if (lines == null) {
            this.lines = new String[0];
            return;
        }
        this.lines = new String[lines.length];
        for (int i = 0; i < lines.length; i++) {
            this.lines[i] = lines[i];
        }
    }

    // Create Boundary Character Line
    public String generateBoundaryLine() {
        return String.valueOf(boundaryChar).repeat(WIDTH) + "\n";
    }

    // Generate Centered Line
    public String generateCenteredLine(String text) {
        if (text.length() > 0) {
            text = " " + text + " ";
        }
        int paddingTotal = WIDTH - text.length();
        int padLeft = paddingTotal / 2;
        int padRight = paddingTotal - padLeft;
        return String.valueOf(boundaryChar).repeat(padLeft) + text +
                String.valueOf(boundaryChar).repeat(padRight) + "\n";
    }

    // Format Greeting Card
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int totalLines = lines.length;
        for (int start = 0; start < totalLines; start += LINES_PER_CARD) {
            if (start > 0) sb.append("\n");

            sb.append(generateBoundaryLine());
            sb.append(generateBoundaryLine());

            int linesLeft = totalLines - start;
            int countThisCard = Math.min(linesLeft, LINES_PER_CARD);
            int extraLines = LINES_PER_CARD - countThisCard;

            for (int i = 0; i < countThisCard; i++) {
                sb.append(generateCenteredLine(lines[start + i]));
            }
            for (int i = 0; i < extraLines; i++) {
                sb.append(generateBoundaryLine());
            }

            sb.append(generateBoundaryLine());
            sb.append(generateBoundaryLine());
        }
        return sb.toString();
    }
}

