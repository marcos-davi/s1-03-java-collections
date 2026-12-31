package training.agenda;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ContactManager manager = new ContactManager();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;
        while (!exit) {
            showMenu();
            int option = readInt(scanner);
            switch (option) {
                case 1 -> handledAddContact(manager, scanner);
                case 2 -> handledShowContacts(manager);
                case 3 -> handledFindContacts(manager, scanner);
                case 4 -> handledUpdatePhoneNumber(manager, scanner);
                case 5 -> handledRemoveContact(manager, scanner);
                case 6 -> exit = true;
                default -> System.out.println("Invalid option.");

            }
        }
        scanner.close();
    }

    private static void handledRemoveContact(ContactManager manager, Scanner scanner) {
    }

    private static void handledUpdatePhoneNumber(ContactManager manager, Scanner scanner) {
    }

    private static void handledFindContacts(ContactManager manager, Scanner scanner) {
    }

    private static void handledShowContacts(ContactManager manager) {
        try {
            List<Contact> allContacts = manager.getAllContacts();
            if (allContacts.isEmpty()) {
                System.out.println("No contacts found.");
                return;
            }
            for (Contact contact : allContacts) {
                System.out.println(
                        contact.getName() + " - " + contact.getPhoneNumber());
            }

        } catch (IOException e) {
            System.out.println("Error reading contacts: " + e.getMessage());
        }
    }

    private static void handledAddContact(ContactManager manager, Scanner scanner) {
        System.out.println("Enter a name.");
        String name = scanner.nextLine();
        if (name.isBlank()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        System.out.println("Enter a phone number.");
        String phoneNumber = scanner.nextLine();
        if (phoneNumber.isBlank()) {
            System.out.println("Phone number cannot be empty.");
            return;
        }
        try {
            manager.addContact(name, phoneNumber);
            System.out.println("Contact added correctly");
        } catch (IOException e) {
            System.out.println("Error saving contact: " + e.getMessage());
        }
    }

    private static void showMenu() {
        System.out.println("1. Add contact.");
        System.out.println("2. Show contacts.");
        System.out.println("3. Find contact.");
        System.out.println("4. Update telephone number.");
        System.out.println("5. Remove contact.");
        System.out.println("6. Exit.");
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            try {
                String input = scanner.nextLine();
                if (input.isBlank()) {
                    System.out.println("Error: The option cannot be empty");
                } else {
                    return Integer.parseInt(input);
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            }
        }
    }
}
