import java.util.Scanner;

public class Castle {
    public static void main(String[] args) {
        // Print to STDOUT
        System.out.println("SHE LIKES MY SPARK!");
        // Print to STDERR
        System.err.println("May all your bacon burn.");

        // Scanner to read from STDIN
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a double: ");
        double speed = scanner.nextDouble();

        // Print the value of speed
        System.out.println(speed);

        // Close the scanner
        scanner.close();
    }
}

