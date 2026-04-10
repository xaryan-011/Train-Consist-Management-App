import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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

        // Reuse bogie list from UC7
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 48));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("AC Sleeper", 80));
        bogies.add(new Bogie("General", 60));

        System.out.println("Original Bogie List:");
        bogies.forEach(System.out::println);

        // Stream filtering: capacity > 60
        List<Bogie> filteredBogies = bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());

        System.out.println("\nFiltered Bogies (capacity > 60):");
        filteredBogies.forEach(System.out::println);

        // Verify original list is unchanged
        System.out.println("\nOriginal List After Filtering (Unchanged):");
        bogies.forEach(System.out::println);
    }
}
import java.util.*;
        import java.util.stream.Collectors;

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

        // Reuse list of Bogie objects
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 48));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("Sleeper", 64));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 30));

        System.out.println("Original Bogie List:");
        bogies.forEach(System.out::println);

        // Grouping bogies by type (name)
        Map<String, List<Bogie>> groupedBogies = bogies.stream()
                .collect(Collectors.groupingBy(b -> b.name));

        System.out.println("\nGrouped Bogies by Type:");

        for (Map.Entry<String, List<Bogie>> entry : groupedBogies.entrySet()) {
            System.out.println("\n" + entry.getKey() + ":");
            for (Bogie b : entry.getValue()) {
                System.out.println("  " + b);
            }
        }

        // Verify original list is unchanged
        System.out.println("\nOriginal List After Grouping (Unchanged):");
        bogies.forEach(System.out::println);
    }
}import java.util.*;
        import java.util.stream.Collectors;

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

        // Reuse list of Bogie objects
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 48));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("Sleeper", 64));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 30));

        System.out.println("Original Bogie List:");
        bogies.forEach(System.out::println);

        // Grouping bogies by type (name)
        Map<String, List<Bogie>> groupedBogies = bogies.stream()
                .collect(Collectors.groupingBy(b -> b.name));

        System.out.println("\nGrouped Bogies by Type:");

        for (Map.Entry<String, List<Bogie>> entry : groupedBogies.entrySet()) {
            System.out.println("\n" + entry.getKey() + ":");
            for (Bogie b : entry.getValue()) {
                System.out.println("  " + b);
            }
        }

        // Verify original list is unchanged
        System.out.println("\nOriginal List After Grouping (Unchanged):");
        bogies.forEach(System.out::println);
    }
}import java.util.ArrayList;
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

        // Reuse list of Bogie objects
        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 48));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("AC Sleeper", 64));
        bogies.add(new Bogie("General", 60));

        System.out.println("Bogie List:");
        bogies.forEach(System.out::println);

        // Stream reduce to calculate total seating capacity
        int totalCapacity = bogies.stream()
                .map(b -> b.capacity)
                .reduce(0, Integer::sum);

        System.out.println("\nTotal Seating Capacity of Train:");
        System.out.println(totalCapacity);
    }
}import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.Scanner;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Regex patterns
        String trainIdRegex = "TRN-\\d{4}";
        String cargoCodeRegex = "PET-[A-Z]{2}";

        Pattern trainPattern = Pattern.compile(trainIdRegex);
        Pattern cargoPattern = Pattern.compile(cargoCodeRegex);

        // User input
        System.out.print("Enter Train ID: ");
        String trainId = sc.nextLine();

        System.out.print("Enter Cargo Code: ");
        String cargoCode = sc.nextLine();

        // Validate Train ID
        Matcher trainMatcher = trainPattern.matcher(trainId);
        boolean isTrainValid = trainMatcher.matches();

        // Validate Cargo Code
        Matcher cargoMatcher = cargoPattern.matcher(cargoCode);
        boolean isCargoValid = cargoMatcher.matches();

        // Output results
        System.out.println("\nValidation Results:");

        if (isTrainValid) {
            System.out.println("Train ID is VALID: " + trainId);
        } else {
            System.out.println("Train ID is INVALID: " + trainId);
        }

        if (isCargoValid) {
            System.out.println("Cargo Code is VALID: " + cargoCode);
        } else {
            System.out.println("Cargo Code is INVALID: " + cargoCode);
        }

        sc.close();
    }
}import java.util.ArrayList;
import java.util.List;

class GoodsBogie {
    String type;   // Cylindrical, Rectangular, etc.
    String cargo;

    public GoodsBogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return type + " Bogie -> " + cargo;
    }
}

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Create list of goods bogies
        List<GoodsBogie> goodsBogies = new ArrayList<>();

        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsBogies.add(new GoodsBogie("Rectangular", "Coal"));
        goodsBogies.add(new GoodsBogie("Box", "Grain"));

        System.out.println("Goods Bogies:");
        goodsBogies.forEach(System.out::println);

        // Safety compliance check using allMatch()
        boolean isSafe = goodsBogies.stream()
                .allMatch(b ->
                        !b.type.equals("Cylindrical") || b.cargo.equals("Petroleum")
                );

        System.out.println("\nSafety Compliance Result:");
        if (isSafe) {
            System.out.println("Train is SAFE for transport.");
        } else {
            System.out.println("Train is NOT SAFE for transport!");
        }
    }
}import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Bogie {
    String name;
    int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return name + " -> " + capacity;
    }
}

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Create dataset of bogies
        List<Bogie> bogies = new ArrayList<>();

        for (int i = 1; i <= 100000; i++) {
            bogies.add(new Bogie("Sleeper-" + i, (i % 100) + 20));
        }

        // ---------------- LOOP APPROACH ----------------
        long startLoop = System.nanoTime();

        List<Bogie> loopFiltered = new ArrayList<>();
        for (Bogie b : bogies) {
            if (b.capacity > 60) {
                loopFiltered.add(b);
            }
        }

        long endLoop = System.nanoTime();
        long loopTime = endLoop - startLoop;

        // ---------------- STREAM APPROACH ----------------
        long startStream = System.nanoTime();

        List<Bogie> streamFiltered = bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());

        long endStream = System.nanoTime();
        long streamTime = endStream - startStream;

        // ---------------- OUTPUT ----------------
        System.out.println("Loop Result Size: " + loopFiltered.size());
        System.out.println("Stream Result Size: " + streamFiltered.size());

        System.out.println("\nExecution Time Comparison:");
        System.out.println("Loop Time   : " + loopTime + " ns");
        System.out.println("Stream Time : " + streamTime + " ns");

        System.out.println("\nResults Match: " +
                (loopFiltered.size() == streamFiltered.size()));
    }
}class InvalidCapacityException extends Exception {
    public InvalidCapacityException(String message) {
        super(message);
    }
}

class PassengerBogie {
    String name;
    int capacity;

    // Constructor with validation
    public PassengerBogie(String name, int capacity) throws InvalidCapacityException {
        if (capacity <= 0) {
            throw new InvalidCapacityException("Capacity must be greater than zero");
        }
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

        try {
            // Valid bogies
            PassengerBogie b1 = new PassengerBogie("Sleeper", 72);
            PassengerBogie b2 = new PassengerBogie("AC Chair", 48);

            System.out.println("Valid Bogies Created:");
            System.out.println(b1);
            System.out.println(b2);

            // Invalid bogies (will throw exception)
            PassengerBogie b3 = new PassengerBogie("First Class", 0);
            System.out.println(b3);

        } catch (InvalidCapacityException e) {
            System.out.println("Exception Occurred: " + e.getMessage());
        }

        // Program continues safely
        System.out.println("\nSystem continues execution...");
    }
}
class CargoSafetyException extends RuntimeException {
    public CargoSafetyException(String message) {
        super(message);
    }
}

class GoodsBogie {
    String type;
    String cargo;

    public GoodsBogie(String type) {
        this.type = type;
    }

    public void assignCargo(String cargo) {
        try {
            // Safety rule: Rectangular bogie cannot carry Petroleum
            if (this.type.equals("Rectangular") && cargo.equals("Petroleum")) {
                throw new CargoSafetyException(
                        "Unsafe Assignment: Rectangular bogies cannot carry Petroleum"
                );
            }

            this.cargo = cargo;
            System.out.println("Cargo assigned successfully: " + type + " -> " + cargo);

        } catch (CargoSafetyException e) {
            System.out.println("Exception: " + e.getMessage());
            System.out.println("Cargo assignment failed for " + type);

        } finally {
            System.out.println("Finalizing assignment process for " + type);
        }
    }
}

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        GoodsBogie b1 = new GoodsBogie("Cylindrical");
        GoodsBogie b2 = new GoodsBogie("Rectangular");
        GoodsBogie b3 = new GoodsBogie("Box");

        // Safe assignment
        b1.assignCargo("Petroleum");

        System.out.println();

        // Unsafe assignment (will trigger exception)
        b2.assignCargo("Petroleum");

        System.out.println();

        // Safe assignment
        b3.assignCargo("Coal");

        System.out.println("\nSystem continues execution safely...");
    }
}public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Passenger bogie capacities (unsorted)
        int[] capacities = {72, 56, 24, 70, 60};

        System.out.println("Before Sorting:");
        printArray(capacities);

        // Bubble Sort implementation
        int n = capacities.length;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (capacities[j] > capacities[j + 1]) {

                    // Swap
                    int temp = capacities[j];
                    capacities[j] = capacities[j + 1];
                    capacities[j + 1] = temp;

                    swapped = true;
                }
            }

            // Optimization: stop if already sorted
            if (!swapped) {
                break;
            }
        }

        System.out.println("\nAfter Sorting (Bubble Sort):");
        printArray(capacities);
    }

    // Helper method to print array
    public static void printArray(int[] arr) {
        for (int cap : arr) {
            System.out.print(cap + " ");
        }
        System.out.println();
    }
}import java.util.Arrays;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Array of bogie type names (unsorted)
        String[] bogieNames = {
                "Sleeper",
                "AC Chair",
                "First Class",
                "General",
                "Luxury"
        };

        System.out.println("Before Sorting:");
        System.out.println(Arrays.toString(bogieNames));

        // Built-in sorting (no manual logic)
        Arrays.sort(bogieNames);

        System.out.println("\nAfter Sorting (Alphabetical Order):");
        System.out.println(Arrays.toString(bogieNames));
    }
}public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Array of bogie IDs (unsorted)
        String[] bogieIds = {
                "BG101",
                "BG205",
                "BG309",
                "BG412",
                "BG550"
        };

        // Search key (you can change this value to test)
        String searchKey = "BG309";

        System.out.println("Bogie IDs in Train:");
        for (String id : bogieIds) {
            System.out.print(id + " ");
        }

        System.out.println("\n\nSearching for: " + searchKey);

        boolean found = false;

        // Linear Search
        for (String id : bogieIds) {
            if (id.equals(searchKey)) {
                found = true;
                break; // early termination
            }
        }

        // Output result
        if (found) {
            System.out.println("Result: Bogie ID FOUND in the train consist.");
        } else {
            System.out.println("Result: Bogie ID NOT FOUND in the train consist.");
        }
    }
}import java.util.Arrays;

public class RailwaySystem {

    /**
     * Searches for a Bogie ID using the Binary Search Algorithm.
     * Precondition: The array must be sorted.
     * * @param bogieIds Array of IDs to search through
     * @param searchKey The ID we are looking for
     * @return true if found, false otherwise
     */
    public boolean searchBogieById(String[] bogieIds, String searchKey) {
        // Handle empty or null arrays
        if (bogieIds == null || bogieIds.length == 0) {
            return false;
        }

        // Ensure data is sorted (Requirement: Unsorted Input Handling)
        Arrays.sort(bogieIds);

        int low = 0;
        int high = bogieIds.length - 1;

        while (low <= high) {
            // Calculate middle index
            int mid = low + (high - low) / 2;

            // Compare key with middle element using lexicographical ordering
            int comparison = searchKey.compareTo(bogieIds[mid]);

            if (comparison == 0) {
                return true; // Match Found
            } else if (comparison > 0) {
                low = mid + 1; // Discard left half
            } else {
                high = mid - 1; // Discard right half
            }
        }

        return false; // Not Found
    }
}import static org.junit.Assert.*;
        import org.junit.Test;

public class BogieSearchTest {

    private final RailwaySystem railwaySystem = new RailwaySystem();

    @Test
    public void testBinarySearch_BogieFound() {
        String[] bogies = {"BG101", "BG205", "BG309", "BG412", "BG550"};
        assertTrue("Should find existing Bogie ID BG309",
                railwaySystem.searchBogieById(bogies, "BG309"));
    }

    @Test
    public void testBinarySearch_BogieNotFound() {
        String[] bogies = {"BG101", "BG205", "BG309", "BG412", "BG550"};
        assertFalse("Should not find non-existent Bogie ID BG999",
                railwaySystem.searchBogieById(bogies, "BG999"));
    }

    @Test
    public void testBinarySearch_FirstElementMatch() {
        String[] bogies = {"BG101", "BG205", "BG309", "BG412", "BG550"};
        assertTrue("Should detect match at the first index",
                railwaySystem.searchBogieById(bogies, "BG101"));
    }

    @Test
    public void testBinarySearch_LastElementMatch() {
        String[] bogies = {"BG101", "BG205", "BG309", "BG412", "BG550"};
        assertTrue("Should detect match at the last index",
                railwaySystem.searchBogieById(bogies, "BG550"));
    }

    @Test
    public void testBinarySearch_SingleElementArray() {
        String[] bogies = {"BG101"};
        assertTrue("Should work with single-element array",
                railwaySystem.searchBogieById(bogies, "BG101"));
    }

    @Test
    public void testBinarySearch_EmptyArray() {
        String[] bogies = {};
        assertFalse("Should return false for empty array",
                railwaySystem.searchBogieById(bogies, "BG101"));
    }

    @Test
    public void testBinarySearch_UnsortedInputHandled() {
        // Data is intentionally unsorted
        String[] bogies = {"BG309", "BG101", "BG550", "BG205", "BG412"};
        assertTrue("Should sort data and then find BG205",
                railwaySystem.searchBogieById(bogies, "BG205"));
    }
}import java.util.Arrays;

public class RailwaySystem {

    /**
     * Searches for a Bogie ID with state validation.
     * * @param bogieIds Array of IDs to search
     * @param searchKey The ID we are looking for
     * @return true if found
     * @throws IllegalStateException if the bogie collection is empty
     */
    public boolean searchWithValidation(String[] bogieIds, String searchKey) {
        // UC20: Defensive Programming - State Validation
        if (bogieIds == null || bogieIds.length == 0) {
            throw new IllegalStateException("Search failed: No bogies are currently attached to the train.");
        }

        // UC19: Logic - Sort and Search
        Arrays.sort(bogieIds);
        int low = 0;
        int high = bogieIds.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int comparison = searchKey.compareTo(bogieIds[mid]);

            if (comparison == 0) {
                return true;
            } else if (comparison > 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return false;
    }
}import static org.junit.Assert.*;
        import org.junit.Test;

public class SearchValidationTest {

    private final RailwaySystem railwaySystem = new RailwaySystem();

    @Test(expected = IllegalStateException.class)
    public void testSearch_ThrowsExceptionWhenEmpty() {
        String[] emptyBogies = {};
        // This should trigger the fail-fast exception
        railwaySystem.searchWithValidation(emptyBogies, "BG101");
    }

    @Test
    public void testSearch_AllowsSearchWhenDataExists() {
        String[] bogies = {"BG101", "BG205"};
        // Should execute without throwing an exception
        try {
            railwaySystem.searchWithValidation(bogies, "BG101");
        } catch (IllegalStateException e) {
            fail("Should not have thrown IllegalStateException when data exists.");
        }
    }

    @Test
    public void testSearch_BogieFoundAfterValidation() {
        String[] bogies = {"BG101", "BG205", "BG309"};
        assertTrue(railwaySystem.searchWithValidation(bogies, "BG205"));
    }

    @Test
    public void testSearch_BogieNotFoundAfterValidation() {
        String[] bogies = {"BG101", "BG205", "BG309"};
        assertFalse(railwaySystem.searchWithValidation(bogies, "BG999"));
    }

    @Test
    public void testSearch_SingleElementValidCase() {
        String[] bogies = {"BG101"};
        assertTrue(railwaySystem.searchWithValidation(bogies, "BG101"));
    }
}
