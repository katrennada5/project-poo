import java.util.Scanner;
import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Animal> animals = new ArrayList<>();
        ArrayList<Employee> employees = new ArrayList<>();
        ArrayList<Feed> feeds = new ArrayList<>();
        ArrayList<VetVisit> visits = new ArrayList<>();
        ArrayList<Transaction> transactions = new ArrayList<>();

        int choice;

        do {
          System.out.println("\n===== FARM MANAGEMENT SYSTEM =====");
         System.out.println("1. Add Animal");
         System.out.println("2. Show Animals");
         System.out.println("3. Add Employee");
         System.out.println("4. Show Employees");
         System.out.println("5. Add Feed");
         System.out.println("6. Show Feeds");
         System.out.println("7. Add Vet Visit");
         System.out.println("8. Show Visits");
         System.out.println("9. Add Transaction");
System.out.println("10. Show Transactions");
System.out.println("0. Exit");
System.out.print("Choose: ");  
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Type: ");
                    String type = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();

                    animals.add(new Animal(id, type, age));
                    break;

                case 2:
                    for (Animal a : animals) {
                        a.display();
                    }
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Role: ");
                    String role = sc.nextLine();

                    employees.add(new Employee(name, role));
                    break;

                case 4:
                    for (Employee e : employees) {
                        e.display();
                    }
                    break;

                case 5:
                    sc.nextLine();
                    System.out.print("Feed name: ");
                    String fname = sc.nextLine();

                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    feeds.add(new Feed(fname, qty));
                    break;

                case 6:
for (Feed f : feeds) {
                        f.display();
                    }
                    break;

                case 7:
                    sc.nextLine();
                    System.out.print("Date: ");
                    String date = sc.nextLine();

                    System.out.print("Note: ");
                    String note = sc.nextLine();

                    visits.add(new VetVisit(date, note));
                    break;

                case 8:
                    for (VetVisit v : visits) {
                        v.display();
                    }
                    break;

                case 9:
                    sc.nextLine();
                    System.out.print("Type (Sale/Purchase): ");
                    String ttype = sc.nextLine();

                    System.out.print("Amount: ");
                    int amount = sc.nextInt();

                    transactions.add(new Transaction(ttype, amount));
                    break;

                case 10:
                    for (Transaction t : transactions) {
                        t.display();
                    }
                    break;

                case 0:
                    System.out.println("Goodbye 👋");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}