package edu.siegelc.assign05;

import java.util.ArrayList;

public class Woods {

    private ArrayList<Giant> giants;

    public Woods() {
        giants = new ArrayList<>();
    }

    public Giant createGiant(String name, String typeName) {
        // If name is empty, return null
        if (name.length() == 0) {
            return null;
        }

        // Create the correct type based on typeName
        switch (typeName.toUpperCase()) {
            case "GIANT":
                return new Giant(name);

            case "TROLL":
                return new Troll(name);

            case "TREE":
                return new Tree(name);

            case "ENT":
                return new Ent(name);

            case "HUORN":
                return new Huorn(name);

            default:
                return null; // Unknown type
        }
    }

    public boolean addGiant(String name, String typeName) {
        Giant g = createGiant(name, typeName);

        if (g != null) {
            giants.add(g);
            return true;
        } else {
            return false;
        }
    }

    public Giant getGiant(int index) {
        if (index >= 0 && index < giants.size()) {
            return giants.get(index);
        }
        return null;
    }

    public void printAllGiants() {
        System.out.println("ALL GIANTS:");
        for (Giant g : giants) {
            System.out.println("- " + g.toString());
        }
    }

    public void printAllTrees() {
        System.out.println("ALL TREES:");
        for (Giant g : giants) {
            if (g instanceof Tree) {
                Tree t = (Tree) g;
                System.out.println("- " + t.toString() + ": " + t.speak());
            }
        }
    }

    public void printAllTrolls() {
        System.out.println("ALL TROLLS:");
        for (Giant g : giants) {
            if (g instanceof Troll) {
                Troll t = (Troll) g;
                System.out.println("- " + t.toString() + ": " + t.cook());
            }
        }
    }
}
