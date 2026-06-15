import java.util.Scanner;

public class ReservationSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("--- ONLINE RESERVATION SYSTEM ---");

        System.out.print("Enter name of the User: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if (username.equals("admin") && password.equals("1234")) {

            System.out.println("\nLogin Successful");
            System.out.println("1. Reservation");
            System.out.println("2. Cancellation");
            System.out.print("Enter your Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Name of the Passenger: ");
                    String name = sc.nextLine();

                    System.out.print("Train Number: ");
                    String trainNo = sc.nextLine();

                    System.out.print("Journey Date: ");
                    String date = sc.nextLine();

                    System.out.println("\nTicket Reserved Successfully!");
                    System.out.println("Passenger: " + name);
                    System.out.println("Train No: " + trainNo);
                    System.out.println("Date: " + date);
                    break;

                case 2:
                    System.out.print("Enter PNR Number: ");
                    String pnr = sc.nextLine();

                    System.out.println("Ticket Cancelled Successfully!");
                    System.out.println("PNR: " + pnr);
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } else {
            System.out.println("Invalid Username or Password");
        }

        sc.close();
    }
                      }
