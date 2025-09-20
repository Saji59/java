import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Customer {
    private String Name, MobileNumber, Email, City, Address;
    private int Age;

    private static Scanner scanner = new Scanner(System.in);
    public static List<Customer> customers = new ArrayList<>();



    public Customer() {
    }

    public Customer(String name, String mobileNumber, String email, String city, String address, int age) {
        this.Name = name;
        this.MobileNumber = mobileNumber;
        this.Email = email;
        this.City = city;
        this.Address = address;
        this.Age = age;
    }

    // Getter and Setter
    public String getName() {
        return Name;
    }

    public void setName(String name) {
        this.Name = name;
    }

    public String getMobileNumber() {
        return MobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.MobileNumber = mobileNumber;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        this.Email = email;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String city) {
        this.City = city;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        this.Address = address;
    }

    public int getAge() {
        return Age;
    }

    public void setAge(int age) {
        this.Age = age;
    }

    public static void showMenu() {
        boolean exit = false;
        while (!exit) {
            System.out.println("\nHome>Customer");
            System.out.println("================");
            System.out.println("1. Insert Customer");
            System.out.println("2. Update Customer");
            System.out.println("3. Delete Customer");
            System.out.println("4. View All Customers");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline left-over

            Customer customer = new Customer();

            switch (choice) {
                case 1:
                    customer.InsertCustomer();
                    break;
                case 2:
                    customer.UpdateCustomer();
                    break;
                case 3:
                    customer.DeleteCustomer();
                    break;
                case 4:
                    System.out.println("\nAll Customers:");
                    ViewAllCustomers();
                    break;
                case 5:
                    exit = true;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid Choice. Please enter a number between 1 and 5.");
            }
        }
    }

    public void InsertCustomer() {
        System.out.print("Enter Customer Name: ");
        this.Name = scanner.nextLine();

        System.out.print("Enter Customer Mobile: ");
        this.MobileNumber = scanner.nextLine();

        System.out.print("Enter Customer Email: ");
        this.Email = scanner.nextLine();

        System.out.print("Enter Customer City: ");
        this.City = scanner.nextLine();

        System.out.print("Enter Customer Address: ");
        this.Address = scanner.nextLine();

        System.out.print("Enter Customer Age: ");
        this.Age = Integer.parseInt(scanner.nextLine());

        customers.add(this);
        System.out.println("Customer Inserted Successfully");
    }

    public void UpdateCustomer() {
        System.out.print("Find Customer By Name: ");
        String findName = scanner.nextLine();
        Customer customer = searchCustomerByName(findName);

        if (customer != null) {
            System.out.print("Enter Customer Name: ");
            customer.setName(scanner.nextLine());

            System.out.print("Enter Customer Mobile: ");
            customer.setMobileNumber(scanner.nextLine());

            System.out.print("Enter Customer Email: ");
            customer.setEmail(scanner.nextLine());

            System.out.print("Enter Customer Address: ");
            customer.setAddress(scanner.nextLine());

            System.out.print("Enter Customer City: ");
            customer.setCity(scanner.nextLine());

            System.out.print("Enter Customer Age: ");
            customer.setAge(Integer.parseInt(scanner.nextLine()));

            System.out.println("Customer Updated Successfully");
        } else {
            System.out.println("Customer Not Found.");
        }
    }

    public void DeleteCustomer() {
        System.out.print("Find Customer By Name: ");
        String findName = scanner.nextLine();
        Customer customer = searchCustomerByName(findName);

        if (customer != null) {
            customers.remove(customer);
            System.out.println("Customer Deleted Successfully");
        } else {
            System.out.println("Customer Not Found for Deletion.");
        }
    }

    public static Customer searchCustomerByName(String name) {
        for (Customer customer : customers) {
            if (customer.getName().equalsIgnoreCase(name)) {
                return customer;
            }
        }
        return null;
    }

    public static void ViewAllCustomers() {
        for (Customer customer : customers) {
            Stack.stackPush(customer);
        }
        Stack.stackDisplay();
    }

    @Override
    public String toString() {
        return "Customer{" +
                "Name='" + Name + '\'' +
                ", MobileNumber='" + MobileNumber + '\'' +
                ", Email='" + Email + '\'' +
                ", City='" + City + '\'' +
                ", Address='" + Address + '\'' +
                ", Age=" + Age +
                '}';
    }

    public static void main(String[] args) {
        showMenu();
    }
}
