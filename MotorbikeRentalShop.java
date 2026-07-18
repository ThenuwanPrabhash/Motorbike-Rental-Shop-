import java.util.*;

public class MotorbikeRentalShop {

    static class Motorbike {
        int id;
        String model;
        double pricePerDay;
        boolean available;

        Motorbike(int id, String model, double pricePerDay) {
            this.id = id;
            this.model = model;
            this.pricePerDay = pricePerDay;
            this.available = true;
        }

        @Override
        public String toString() {
            return String.format("ID: %-4d | Model: %-15s | Price/Day: Rs.%-8.2f | Status: %s",
                    id, model, pricePerDay, available ? "Available" : "Rented");
        }
    }

    static class Customer {
        String name;
        String phone;
        String nic;

        Customer(String name, String phone, String nic) {
            this.name = name;
            this.phone = phone;
            this.nic = nic;
        }

        @Override
        public String toString() {
            return name + " (" + phone + ", NIC: " + nic + ")";
        }
    }

    static class RentalRecord {
        Motorbike bike;
        Customer customer;
        int days;
        double totalCost;
        String action; 

        RentalRecord(Motorbike bike, Customer customer, int days, double totalCost, String action) {
            this.bike = bike;
            this.customer = customer;
            this.days = days;
            this.totalCost = totalCost;
            this.action = action;
        }

        @Override
        public String toString() {
            if (action.equals("RENTED")) {
                return String.format("[%s] %s (NIC: %s) -> %s | %d day(s) | Rs.%.2f",
                        action, customer.name, customer.nic, bike.model, days, totalCost);
            }
            return String.format("[%s] %s -> %s | %d day(s) | Rs.%.2f",
                    action, customer.name, bike.model, days, totalCost);
        }
    }

    private ArrayList<Motorbike> bikes = new ArrayList<>();
    private Queue<Customer> waitingQueue = new LinkedList<>();
    private Stack<RentalRecord> rentalHistory = new Stack<>();

    private int nextBikeId = 1;
    private Scanner sc = new Scanner(System.in);


    private Motorbike findBikeById(int id) {
        for (Motorbike b : bikes) {
            if (b.id == id) return b;
        }
        return null;
    }

    private Motorbike findAvailableBikeByModel(String model) {
        for (Motorbike b : bikes) {
            if (b.model.equalsIgnoreCase(model) && b.available) return b;
        }
        return null;
    }

    
    private void sortBikesByPrice() {
        int n = bikes.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (bikes.get(j).pricePerDay > bikes.get(j + 1).pricePerDay) {
                    Motorbike temp = bikes.get(j);
                    bikes.set(j, bikes.get(j + 1));
                    bikes.set(j + 1, temp);
                }
            }
        }
    }


    private void addBike() {
        System.out.print("Enter bike model: ");
        String model = sc.nextLine();
        System.out.print("Enter price per day (Rs.): ");
        double price = Double.parseDouble(sc.nextLine());
        bikes.add(new Motorbike(nextBikeId++, model, price));
        System.out.println("Bike added successfully.\n");
    }

    private void viewBikes() {
        if (bikes.isEmpty()) {
            System.out.println("No bikes in the shop yet.\n");
            return;
        }
        System.out.println("----- Motorbike List -----");
        for (Motorbike b : bikes) System.out.println(b);
        System.out.println();
    }

    private void rentBike() {
        System.out.print("Enter customer name: ");
        String name = sc.nextLine();
        System.out.print("Enter customer phone: ");
        String phone = sc.nextLine();
        System.out.print("Enter customer NIC number: ");
        String nic = sc.nextLine();
        Customer customer = new Customer(name, phone, nic);

        System.out.print("Enter bike model you want to rent: ");
        String model = sc.nextLine();

        Motorbike bike = findAvailableBikeByModel(model);

        if (bike == null) {
            System.out.println("Sorry, no available bike of that model right now.");
            waitingQueue.add(customer);
            System.out.println(customer.name + " added to the waiting queue.\n");
            return;
        }

        System.out.print("Enter number of rental days: ");
        int days = Integer.parseInt(sc.nextLine());
        double cost = days * bike.pricePerDay;

        bike.available = false;
        RentalRecord record = new RentalRecord(bike, customer, days, cost, "RENTED");
        rentalHistory.push(record);

        System.out.printf("Bike rented successfully! Total cost: Rs.%.2f%n%n", cost);
    }

    private void returnBike() {
        System.out.print("Enter bike ID to return: ");
        int id = Integer.parseInt(sc.nextLine());
        Motorbike bike = findBikeById(id);

        if (bike == null) {
            System.out.println("Bike not found.\n");
            return;
        }
        if (bike.available) {
            System.out.println("This bike is not currently rented.\n");
            return;
        }

        bike.available = true;
        RentalRecord record = new RentalRecord(bike, new Customer("N/A", "N/A", "N/A"), 0, 0, "RETURNED");
        rentalHistory.push(record);
        System.out.println("Bike returned successfully.");

        
        if (!waitingQueue.isEmpty()) {
            Customer next = waitingQueue.poll();
            System.out.println("Notifying next customer from waiting queue: " + next);
        }
        System.out.println();
    }

    private void removeBike() {
        System.out.print("Enter bike ID to remove: ");
        int id = Integer.parseInt(sc.nextLine());
        Motorbike bike = findBikeById(id);

        if (bike == null) {
            System.out.println("Bike not found.\n");
            return;
        }
        if (!bike.available) {
            System.out.println("Cannot remove this bike because it is currently rented out.\n");
            return;
        }

        bikes.remove(bike);
        System.out.println("Bike model \"" + bike.model + "\" (ID: " + bike.id + ") removed successfully.\n");
    }

    private void viewWaitingQueue() {
        if (waitingQueue.isEmpty()) {
            System.out.println("Waiting queue is empty.\n");
            return;
        }
        System.out.println("----- Waiting Queue -----");
        int pos = 1;
        for (Customer c : waitingQueue) {
            System.out.println(pos++ + ". " + c);
        }
        System.out.println();
    }

    private void viewRentalHistory() {
        if (rentalHistory.isEmpty()) {
            System.out.println("No rental history yet.\n");
            return;
        }
        System.out.println("----- Rental History (most recent first) -----");
        
        for (int i = rentalHistory.size() - 1; i >= 0; i--) {
            System.out.println(rentalHistory.get(i));
        }
        System.out.println();
    }

    private void sortAndShowBikes() {
        sortBikesByPrice();
        System.out.println("Bikes sorted by price (low to high):");
        viewBikes();
    }

    private void searchBike() {
        System.out.print("Enter bike ID to search: ");
        int id = Integer.parseInt(sc.nextLine());
        Motorbike bike = findBikeById(id);
        if (bike == null) {
            System.out.println("Bike not found.\n");
        } else {
            System.out.println("Bike found -> " + bike + "\n");
        }
    }

    

    private void run() {
        // Preload a few sample bikes for convenience
        bikes.add(new Motorbike(nextBikeId++, "Honda Dio", 1500));
        bikes.add(new Motorbike(nextBikeId++, "Yamaha FZ", 2000));
        bikes.add(new Motorbike(nextBikeId++, "TVS Ntorq", 1800));

        boolean running = true;
        while (running) {
            System.out.println("========= Motorbike Rental Shop =========");
            System.out.println("1. Add New Bike");
            System.out.println("2. View All Bikes");
            System.out.println("3. Rent a Bike");
            System.out.println("4. Return a Bike");
            System.out.println("5. Remove Bike Model");
            System.out.println("6. View Waiting Queue");
            System.out.println("7. View Rental History");
            System.out.println("8. Sort Bikes by Price");
            System.out.println("9. Search Bike by ID");
            System.out.println("10. Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine();
            System.out.println();

            switch (choice) {
                case "1": addBike(); break;
                case "2": viewBikes(); break;
                case "3": rentBike(); break;
                case "4": returnBike(); break;
                case "5": removeBike(); break;
                case "6": viewWaitingQueue(); break;
                case "7": viewRentalHistory(); break;
                case "8": sortAndShowBikes(); break;
                case "9": searchBike(); break;
                case "10":
                    running = false;
                    System.out.println("Thank you for using Motorbike Rental Shop System!");
                    break;
                default:
                    System.out.println("Invalid option. Try again.\n");
            }
        }
        sc.close();
    }

    public static void main(String[] args) {
        new MotorbikeRentalShop().run();
    }
}
