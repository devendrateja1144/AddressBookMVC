import java.util.Scanner;
import model.*;
import view.*;
import controller.*;

public class Main {
    public static void main(String[] args) {
        ContactModel model = new ContactModel();
        ContactView view = new ContactView();
        ContactController controller = new ContactController(model, view);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Address Book Menu =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Search by Name");
            System.out.println("5. Search by Phone");
            System.out.println("6. Search by Email");
            System.out.println("7. Sort by Name");
            System.out.println("8. Sort by Phone");
            System.out.println("9. Sort by Email");
            System.out.println("10. Show All Contacts");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();
                    controller.addContact(name, phone, email, address);
                    break;

                case 2:
                    controller.showAllContacts();
                    System.out.print("Enter contact number to edit: ");
                    int editIndex = sc.nextInt() - 1;
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    name = sc.nextLine();
                    System.out.print("Enter New Phone: ");
                    phone = sc.nextLine();
                    System.out.print("Enter New Email: ");
                    email = sc.nextLine();
                    System.out.print("Enter New Address: ");
                    address = sc.nextLine();
                    controller.editContact(editIndex, name, phone, email, address);
                    break;

                case 3:
                    controller.showAllContacts();
                    System.out.print("Enter contact number to delete: ");
                    int deleteIndex = sc.nextInt() - 1;
                    sc.nextLine();
                    controller.deleteContact(deleteIndex);
                    break;

                case 4:
                    System.out.print("Enter Name to search: ");
                    name = sc.nextLine();
                    controller.searchByName(name);
                    break;

                case 5:
                    System.out.print("Enter Phone to search: ");
                    phone = sc.nextLine();
                    controller.searchByPhone(phone);
                    break;

                case 6:
                    System.out.print("Enter Email to search: ");
                    email = sc.nextLine();
                    controller.searchByEmail(email);
                    break;

                case 7:
                    controller.sortByName();
                    break;

                case 8:
                    controller.sortByPhone();
                    break;

                case 9:
                    controller.sortByEmail();
                    break;

                case 10:
                    controller.showAllContacts();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
