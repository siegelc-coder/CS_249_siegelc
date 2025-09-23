package edu.siegelc.assign02;

import java.util.Scanner;

public class Armada {

    public static void main(String[] args) {

        // scan for System.in
        Scanner input = new Scanner(System.in);

        // make SpaceVessel object
        SpaceVessel vessel = new SpaceVessel();

        // ask for vessel name
        System.out.println("Enter vessel name:");
        String name = input.nextLine();  // Read entire line

        // ask for length and weight of the spaceship
        System.out.println("Enter length and weight:");
        String line = input.nextLine(); // Read entire line

        // create scanner for parsing the numbers
        Scanner parseLine = new Scanner(line);
        int length = parseLine.nextInt();
        int weight = parseLine.nextInt();
        parseLine.close();  // close the temporary scanner

        // store value data into variables
        vessel.setName(name);
        vessel.setLength(length);
        vessel.setWeight(weight);

        // print data to string
        System.out.println(vessel.toString());

        // end program
        input.close();
    }
}
