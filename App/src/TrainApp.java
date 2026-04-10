import java.util.ArrayList;
import java.util.List;

abstract class Bogie {
    protected String id;
    protected String type;

    public Bogie(String id, String type) {
        this.id = id;
        this.type = type;
    }

    public abstract void displayDetails();
}

class PassengerBogie extends Bogie {
    private int seatCapacity;

    public PassengerBogie(String id, String type, int seatCapacity) {
        super(id, type);
        this.seatCapacity = seatCapacity;
    }

    public void displayDetails() {
        System.out.println("Passenger Bogie | ID: " + id + " | Type: " + type + " | Seats: " + seatCapacity);
    }
}

class GoodsBogie extends Bogie {
    private String cargoType;

    public GoodsBogie(String id, String type, String cargoType) {
        super(id, type);
        this.cargoType = cargoType;
    }

    public void displayDetails() {
        System.out.println("Goods Bogie | ID: " + id + " | Type: " + type + " | Cargo: " + cargoType);
    }
}

class Train {
    private String trainName;
    private List<Bogie> bogies;

    public Train(String trainName) {
        this.trainName = trainName;
        this.bogies = new ArrayList<>();
    }

    public void addBogie(Bogie bogie) {
        bogies.add(bogie);
    }

    public void displaySummary() {
        System.out.println("Train Name: " + trainName);
        System.out.println("Total Bogies: " + bogies.size());

        for (Bogie b : bogies) {
            b.displayDetails();
        }
    }
}

public class Train_Management {
    public static void main(String[] args) {

        Train train = new Train("Express Line");

        train.addBogie(new PassengerBogie("P1", "Sleeper", 72));
        train.addBogie(new PassengerBogie("P2", "AC Chair", 60));
        train.addBogie(new GoodsBogie("G1", "Rectangular", "Coal"));
        train.addBogie(new GoodsBogie("G2", "Cylindrical", "Oil"));

        train.displaySummary();
    }
}
import java.util.ArrayList;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Create ArrayList for passenger bogies
        ArrayList<String> passengerBogies = new ArrayList<>();

        // Add bogies
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        // Display bogies after insertion
        System.out.println("Passenger Bogies after addition:");
        System.out.println(passengerBogies);

        // Remove one bogie (AC Chair)
        passengerBogies.remove("AC Chair");

        // Display bogies after removal
        System.out.println("\nPassenger Bogies after removal of AC Chair:");
        System.out.println(passengerBogies);

        // Check existence of Sleeper bogie
        if (passengerBogies.contains("Sleeper")) {
            System.out.println("\nSleeper bogie exists in the train consist.");
        } else {
            System.out.println("\nSleeper bogie does NOT exist in the train consist.");
        }

        // Final state of list
        System.out.println("\nFinal Train Consist:");
        System.out.println(passengerBogies);
    }
}import java.util.HashSet;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Create HashSet for bogie IDs (ensures uniqueness)
        HashSet<String> bogieIds = new HashSet<>();

        // Add bogie IDs (including duplicates intentionally)
        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");
        bogieIds.add("BG101"); // duplicate
        bogieIds.add("BG102"); // duplicate
        bogieIds.add("BG104");

        // Display final set of unique bogie IDs
        System.out.println("Unique Bogie IDs in Train Consist:");
        System.out.println(bogieIds);
    }
}import java.util.LinkedList;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Create LinkedList for train consist (maintains order)
        LinkedList<String> trainConsist = new LinkedList<>();

        // Add bogies in sequence
        trainConsist.add("Engine");
        trainConsist.add("Sleeper");
        trainConsist.add("AC");
        trainConsist.add("Cargo");
        trainConsist.add("Guard");

        System.out.println("Initial Train Consist:");
        System.out.println(trainConsist);

        // Insert Pantry Car at position 2 (index starts from 0)
        trainConsist.add(2, "Pantry Car");

        System.out.println("\nAfter adding Pantry Car at position 2:");
        System.out.println(trainConsist);

        // Remove first bogie (Engine removed as per requirement)
        trainConsist.removeFirst();

        // Remove last bogie (Guard removed as per requirement)
        trainConsist.removeLast();

        System.out.println("\nAfter removing first and last bogie:");
        System.out.println(trainConsist);

        // Final ordered train consist
        System.out.println("\nFinal Train Consist:");
        System.out.println(trainConsist);
    }
}import java.util.LinkedHashSet;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Create LinkedHashSet for train formation (unique + insertion order preserved)
        LinkedHashSet<String> trainFormation = new LinkedHashSet<>();

        // Attach bogies
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

        // Attempt to add a duplicate bogie
        trainFormation.add("Sleeper"); // duplicate ignored automatically

        // Display final formation
        System.out.println("Final Train Formation (Insertion Order Preserved, No Duplicates):");
        System.out.println(trainFormation);
    }
}
import java.util.HashMap;
import java.util.Map;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Create HashMap to store bogie-capacity mapping
        HashMap<String, Integer> bogieCapacityMap = new HashMap<>();

        // Insert bogie capacity data
        bogieCapacityMap.put("Sleeper", 72);
        bogieCapacityMap.put("AC Chair", 48);
        bogieCapacityMap.put("First Class", 24);

        // Display bogie-capacity details using entrySet()
        System.out.println("Bogie Capacity Details:");

        for (Map.Entry<String, Integer> entry : bogieCapacityMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue() + " seats");
        }
    }
}import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Bogie {
    String name;
    int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return name + " -> " + capacity + " seats";
    }
}

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Create list of passenger bogies
        List<Bogie> bogies = new ArrayList<>();

        // Add bogies with capacities
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 48));
        bogies.add(new Bogie("First Class", 24));

        System.out.println("Before Sorting:");
        for (Bogie b : bogies) {
            System.out.println(b);
        }

        // Sort bogies by capacity using Comparator
        bogies.sort(Comparator.comparingInt(b -> b.capacity));

        System.out.println("\nAfter Sorting by Capacity (Ascending):");
        for (Bogie b : bogies) {
            System.out.println(b);
        }
    }
}
