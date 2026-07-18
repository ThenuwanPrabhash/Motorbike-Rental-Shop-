# Motorbike Rental Shop Management System

A simple console-based Java application for managing a motorbike rental shop — built as a practical assignment for **Data Structures and Algorithms (ICT 143-2)**, Uva Wellassa University of Sri Lanka.

The system lets a shop owner add bikes, rent them out (capturing customer name, phone, and NIC number), accept returns, manage a waiting list when a bike model is sold out, remove bikes from the fleet, and keep a full rental history — all from a single Java file.

---

## Features

- Add new motorbikes to the fleet
- View all bikes and their availability status
- Rent a bike to a customer (name, phone, NIC number, and rental days)
- Return a rented bike
- Remove a bike model from the fleet (blocked if it's currently rented out)
- Automatic FIFO waiting queue for customers when a requested model isn't available
- View rental transaction history (most recent first)
- Sort bikes by rental price (bubble sort)
- Search a bike by its ID (linear search)

---

## Data Structures Used

| Data Structure | Used For | Why |
|---|---|---|
| `ArrayList<Motorbike>` | Bike inventory | Dynamic sizing, fast indexed access for sorting and iteration |
| `Queue<Customer>` (`LinkedList`) | Customer waiting list | FIFO order — first customer to wait is served first |
| `Stack<RentalRecord>` | Rental transaction history | LIFO order — most recent transaction always shows first |

## Algorithms Implemented

- **Linear Search** — find a bike by ID or by an available model, O(n)
- **Bubble Sort** — sort the bike fleet by rental price, O(n²)

---

## Project Structure

```
motorbike-rental-shop/
├── MotorbikeRentalShop.java   # Single-file source code
└── README.md                  # This file
```

---

## Getting Started

### Prerequisites
- Java Development Kit (JDK) 8 or later installed
- Verify with:
  ```bash
  java -version
  javac -version
  ```

### Setup & Run

1. Clone the repository
   ```bash
   git clone https://github.com/<your-username>/motorbike-rental-shop.git
   cd motorbike-rental-shop
   ```

2. Compile the program
   ```bash
   javac MotorbikeRentalShop.java
   ```

3. Run the program
   ```bash
   java MotorbikeRentalShop
   ```

4. Use the on-screen menu to interact with the system:
   ```
   ========= Motorbike Rental Shop =========
   1. Add New Bike
   2. View All Bikes
   3. Rent a Bike
   4. Return a Bike
   5. Remove Bike Model
   6. View Waiting Queue
   7. View Rental History
   8. Sort Bikes by Price
   9. Search Bike by ID
   10. Exit
   ```

The app starts with three sample bikes (Honda Dio, Yamaha FZ, TVS Ntorq) pre-loaded so you can try it out immediately.

---

## Sample Usage

```
Choose an option: 3

Enter customer name: John Silva
Enter customer phone: 0771234567
Enter customer NIC number: 200012345678
Enter bike model you want to rent: Honda Dio
Enter number of rental days: 3
Bike rented successfully! Total cost: Rs.4500.00
```

---

## Assignment Info

- **Module:** Data Structures and Algorithms (ICT 143-2)
- **Department:** Information and Communication Technology
- **Faculty:** Technological Studies
- **University:** Uva Wellassa University of Sri Lanka

---

## Possible Future Improvements

- File or database persistence (currently in-memory only, data resets on exit)
- Graphical user interface (Swing/JavaFX)
- HashMap for faster customer lookup
- Binary search tree for auto-sorted bike inventory

---

## License

This project was created for academic purposes as part of a university assignment.
