import exception.ContactNotFoundException;
import exception.DuplicateContactException;
import model.Contact;
import service.ContactManager;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ContactManager manager = new ContactManager();

        int choice;

        do {

            System.out.println("\n===== CONTACT MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Update Contact");
            System.out.println("5. Delete Contact");
            System.out.println("6. View Recent Contacts");
            System.out.println("0. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Phone Number: ");
                        String phone = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        Contact contact =
                                new Contact(name, phone, email);

                        manager.addContact(contact);

                        break;

                    case 2:

                        manager.viewAllContacts();

                        break;

                    case 3:

                        System.out.print("Enter Name to Search: ");
                        String searchName = sc.nextLine();

                        Contact found =
                                manager.searchContact(searchName);

                        System.out.println(found);

                        break;

                    case 4:

                        System.out.print("Enter Existing Name: ");
                        String oldName = sc.nextLine();

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Phone: ");
                        String newPhone = sc.nextLine();

                        System.out.print("Enter New Email: ");
                        String newEmail = sc.nextLine();

                        manager.updateContact(
                                oldName,
                                newName,
                                newPhone,
                                newEmail
                        );

                        break;

                    case 5:

                        System.out.print("Enter Name to Delete: ");
                        String deleteName = sc.nextLine();

                        manager.deleteContact(deleteName);

                        break;

                    case 6:

                        manager.viewRecentContacts();

                        break;

                    case 0:

                        System.out.println("Thank You!");

                        break;

                    default:

                        System.out.println("Invalid Choice.");
                }

            } catch (DuplicateContactException e) {

                System.out.println(e.getMessage());

            } catch (ContactNotFoundException e) {

                System.out.println(e.getMessage());

            } catch (Exception e) {

                System.out.println("Something went wrong.");
            }

        } while (choice != 0);

        sc.close();
    }
}