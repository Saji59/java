import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Bus {
    private String busNumber;
    private int totalSeats;
    private String startingPoint;
    private String endingPoint;
    private LocalTime startingTime;
    private double fare;
    private List<ReservationEntry> reservations;
    private Queue waitingList;

    private static Scanner scanner = new Scanner(System.in);

    public Bus() {
        this.reservations = new ArrayList<>();
        this.waitingList = new Queue();
    }

    public Bus(String busNumber, int totalSeats, String startingPoint, String endingPoint, LocalTime startingTime, double fare) {
        this.busNumber = busNumber;
        this.totalSeats = totalSeats;
        this.startingPoint = startingPoint;
        this.endingPoint = endingPoint;
        this.startingTime = startingTime;
        this.fare = fare;
        this.reservations = new ArrayList<>();
        this.waitingList = new Queue();
    }

    // Getters and setters

    public String getBusNumber() {
        return busNumber;
    }

    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public String getStartingPoint() {
        return startingPoint;
    }

    public void setStartingPoint(String startingPoint) {
        this.startingPoint = startingPoint;
    }

    public String getEndingPoint() {
        return endingPoint;
    }

    public void setEndingPoint(String endingPoint) {
        this.endingPoint = endingPoint;
    }

    public LocalTime getStartingTime() {
        return startingTime;
    }

    public void setStartingTime(LocalTime startingTime) {
        this.startingTime = startingTime;
    }

    public double getFare() {
        return fare;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }

    public List<ReservationEntry> getReservations() {
        return reservations;
    }

    public Queue getWaitingList() {
        return waitingList;
    }

    public static void showMenu() {

        Bus bus = new Bus();

    boolean exit = false;
    while (!exit) {
        System.out.println("\nHome > Bus Management");
        System.out.println("==================");
        System.out.println("1. Insert Bus");
        System.out.println("2. Update Bus");
        System.out.println("3. Delete Bus");
        System.out.println("4. View All Buses");
        System.out.println("5. Search Buses by Route and Time");
        System.out.println("6. Reserve Bus");
        System.out.println("7. Cancel Reservation");
        System.out.println("8. Promote from Waiting List");
        System.out.println("9. Exit");
        System.out.print("Enter your choice: ");

        try {
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    bus.insertBus();
                    break;
                case 2:
                    bus.updateBus();
                    break;
                case 3:
                    bus.deleteBus();
                    break;
                case 4:
                    
                    viewAllBuses();
                    break;
                case 5:
                    searchBusesByRouteAndTime();
                    break;
                case 6:
                    System.out.print("Enter Bus Number to reserve: ");
                    String busNumberToReserve = scanner.nextLine();
                    Bus busToReserve = searchBusByNumber(busNumberToReserve);
                    if (busToReserve != null) {
                        busToReserve.reserveBus();
                    } else {
                        System.out.println("Bus not found for reservation.");
                    }
                    break;
                case 7:
                    System.out.println("Cancel Reservation:");
                    bus.cancelReservation();
                    break;
                case 8:
                    System.out.println("Promote from Waiting List:");
                    bus.promoteFromWaitingList();
                    break;
                case 9:
                    exit = true;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 9.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a valid integer.");
            scanner.nextLine(); // clear the invalid input from the scanner
        } catch (DateTimeParseException e) {
            System.out.println("Invalid time format. Please enter time in HH:mm format.");
            scanner.nextLine(); // clear the invalid input from the scanner
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. Please enter a valid number.");
        }
    }
}


    public void insertBus() {
        try {
            System.out.print("Enter Bus Number: ");
            this.busNumber = scanner.nextLine();

            System.out.print("Enter Total Seats: ");
            this.totalSeats = Integer.parseInt(scanner.nextLine());

            System.out.print("Enter Starting Point: ");
            this.startingPoint = scanner.nextLine();

            System.out.print("Enter Ending Point: ");
            this.endingPoint = scanner.nextLine();

            System.out.print("Enter Starting Time (HH:mm): ");
            String startTimeStr = scanner.nextLine();
            this.startingTime = LocalTime.parse(startTimeStr);

            System.out.print("Enter Fare: ");
            this.fare = Double.parseDouble(scanner.nextLine());
            DB.busses.add(this);
            System.err.println("Bus inserted successfully");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. Please enter a valid number.");
        } catch (DateTimeParseException e) {
            System.out.println("Invalid time format. Please enter time in HH:mm format.");
        }
    }

    

    public void updateBus() {
        try {
            System.out.print("Enter Bus Number to update: ");
            String findBusNumber = scanner.nextLine();
            Bus bus = searchBusByNumber(findBusNumber);
            Bus newBus = new Bus();

            if (bus != null) {
                System.out.print("Enter Bus Number: ");
                newBus.setBusNumber(scanner.nextLine());

                System.out.print("Enter Total Seats: ");
                newBus.setTotalSeats(Integer.parseInt(scanner.nextLine()));

                System.out.print("Enter Starting Point: ");
                newBus.setStartingPoint(scanner.nextLine());

                System.out.print("Enter Ending Point: ");
                newBus.setEndingPoint(scanner.nextLine());

                System.out.print("Enter Starting Time (HH:mm): ");
                String startTimeStr = scanner.nextLine();
                newBus.setStartingTime(LocalTime.parse(startTimeStr));

                System.out.print("Enter Fare: ");
                newBus.setFare(Double.parseDouble(scanner.nextLine()));

                int index = DB.busses.indexOf(bus);
                DB.busses.set(index, newBus);
                System.err.println("Bus updated successfully");
            } else {
                System.out.println("Bus not found.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format. Please enter a valid number.");
        } catch (DateTimeParseException e) {
            System.out.println("Invalid time format. Please enter time in HH:mm format.");
        }
    }

    public void deleteBus() {
        System.out.print("Enter Bus Number to delete: ");
        String findBusNumber = scanner.nextLine();
        Bus bus = searchBusByNumber(findBusNumber);

        if (bus != null) {
            DB.busses.remove(bus);
            System.err.println("Bus deleted successfully");
        } else {
            System.out.println("Bus not found for delete.");
        }
    }

    public void reserveBus() {
        System.out.print("Enter Customer Name: ");
        String customerName = scanner.nextLine();

        System.out.print("Enter Seat Number: ");
        int seatNumber = scanner.nextInt();
        scanner.nextLine(); // Consume newline left-over

        LocalDateTime now = LocalDateTime.now();
        ReservationEntry reservation = new ReservationEntry(customerName, now, seatNumber);

        if (reservations.size() < totalSeats) {
            reservations.add(reservation);
            System.out.println("Seat " + seatNumber + " reserved successfully for " + customerName);
        } else {
            waitingList.enqueue(reservation);
            System.out.println("Bus is full. Added " + customerName + " to the waiting list for seat " + seatNumber);
        }
    }

    public static Bus searchBusByNumber(String busNumber) {
        for (Bus bus : DB.busses) {
            if (bus.getBusNumber().equalsIgnoreCase(busNumber)) {
                return bus;
            }
        }
        return null;
    }

    public static List<Bus> searchBusesByRouteAndTime() {
        System.out.print("Enter Starting Point: ");
        String startingPoint = scanner.nextLine();

        System.out.print("Enter Ending Point: ");
        String endingPoint = scanner.nextLine();

        System.out.print("Enter Starting Time (HH:mm): ");
        String startTimeStr = scanner.nextLine();

        LocalTime startingTime = LocalTime.parse(startTimeStr);
        List<Bus> foundBuses = new ArrayList<>();

        for (Bus bus : DB.busses) {
            if (bus.getStartingPoint().equalsIgnoreCase(startingPoint) &&
                    bus.getEndingPoint().equalsIgnoreCase(endingPoint) &&
                    bus.getStartingTime().equals(startingTime)) {
                foundBuses.add(bus);
            }
        }

        if (foundBuses.isEmpty()) {
            System.out.println("\nBuses not found for route " + startingPoint + " to " + endingPoint + " at " + startTimeStr);
        } else {
            System.out.println("\nBuses found for route " + startingPoint + " to " + endingPoint + " at " + startTimeStr + ":");
            for (Bus bus : foundBuses) {
                System.out.println(bus);
            }
        }

        return foundBuses;
    }

    public static void viewAllBuses() {
        System.out.println("\nAll Buses:");
        for (Bus bus : DB.busses) {
            System.out.println(bus);
        }
    }

    public void cancelReservation() {
        System.out.print("Enter Customer Name to cancel reservation: ");
        String customerName = scanner.nextLine();

        boolean found = false;
        for (ReservationEntry reservation : reservations) {
            if (reservation.getCustomerName().equalsIgnoreCase(customerName)) {
                reservations.remove(reservation);
                found = true;
                System.out.println("Reservation cancelled for " + customerName);
                break;
            }
        }

        if (!found) {
            System.out.println("Reservation not found for " + customerName);
        }

        // Check waiting list and notify if possible
        notifyWaitingList();
    }

private void notifyWaitingList() {
    if (!waitingList.isEmpty()) {
        List<ReservationEntry> notifiedEntries = new ArrayList<>();
        QNode current = waitingList.getFront();

        while (current != null) {
            ReservationEntry waitingEntry = current.resevation;
            int requestedSeat = waitingEntry.getSeatNumber();
            boolean seatAvailable = reservations.stream().noneMatch(reservation -> reservation.getSeatNumber() == requestedSeat);
            
            if (seatAvailable) {
                reservations.add(waitingEntry);
                notifiedEntries.add(waitingEntry);
                System.out.println("Notified " + waitingEntry.getCustomerName() + " from waiting list for seat " + requestedSeat);
                current = current.next;
                waitingList.dequeue(); // Remove from waiting list
            } else {
                current = current.next;
            }
        }
    }
}

     private void promoteFromWaitingList() {
        if (!waitingList.isEmpty()) {
            ReservationEntry nextReservation = waitingList.dequeue();
            reservations.add(nextReservation);
            System.out.println("Promoted " + nextReservation.getCustomerName() + " from waiting list");
        }
    }
    

    @Override
    public String toString() {
        return "Bus{" +
                "busNumber='" + busNumber + '\'' +
                ", totalSeats=" + totalSeats +
                ", startingPoint='" + startingPoint + '\'' +
                ", endingPoint='" + endingPoint + '\'' +
                ", startingTime=" + startingTime +
                ", fare=" + fare +
                '}';
        
    }
}