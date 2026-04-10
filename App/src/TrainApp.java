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
