

import java.util.ArrayList;
import java.util.Scanner;

class Main {

    public static class Contact {
        String name;
        String type;
        ArrayList<String> numbers;

        public Contact(String name, String type, String number) {
            this.name = name;
            this.type = type;
            this.numbers = new ArrayList<>();
            this.numbers.add(number);
        }
    }

    static Scanner input = new Scanner(System.in);
    static ArrayList<Contact> contacts = new ArrayList<>();

    public static void main(String[] args) {
        int choice;
        do {
            printMenu();
            if (input.hasNextInt()) {
                choice = input.nextInt();
                input.nextLine();
            } else {
                System.out.println("Error: Invalid input. Please enter a number.");
                input.nextLine();
                choice = 0;
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("How many contacts do you want to add? ");
                    int count = input.nextInt();
                    input.nextLine();
                    for (int i = 0; i < count; i++) {
                        System.out.println("\nAdding Contact #" + (i + 1) + ":");
                        addContact();
                    }
                    break;
                case 2: searchByName(); break;
                case 3: searchByNumber(); break;
                case 4: deleteByName(); break;
                case 5: deleteByNumber(); break;
                case 6: printAllContacts(); break;
                case 7: System.out.println("GoodBy"); break;
                default: System.out.println("Error: Invalid choice");
            }
        } while (choice != 7);
    }

    static void printMenu() {
        System.out.println("\nWelcome to our Address book, please to find what you want");
        System.out.println("1. Add new contact.");
        System.out.println("2. Search by name.");
        System.out.println("3. Search by number.");
        System.out.println("4. Delete contact by name.");
        System.out.println("5. Delete contact by number.");
        System.out.println("6. Show all contacts.");
        System.out.println("7. Exit");
        System.out.print("Please to enter your choice: ");
    }

    static void addContact() {
        System.out.print("Enter contact name: ");
        String name = input.nextLine();

        System.out.print("Enter contact type (Family, Personal, Work, Other): ");
        String type = input.nextLine();

        if (!type.equalsIgnoreCase("Family") && !type.equalsIgnoreCase("Personal") &&
                !type.equalsIgnoreCase("Work") && !type.equalsIgnoreCase("Other")) {
            type = "Other";
            System.out.println("Invalid type. Contact placed in: Other");
        } else {
            System.out.println("Contact placed in: " + type);
        }

        System.out.print("Enter contact number: ");
        String number = input.nextLine();

        for (Contact c : contacts) {
            if (c.numbers.contains(number)) {
                System.out.println("Rejected: Number already exists.");
                return;
            }
        }

        for (Contact c : contacts) {
            if (c.name.equalsIgnoreCase(name)) {
                c.numbers.add(number);
                System.out.println("Success: Number added to existing contact.");
                return;
            }
        }

        contacts.add(new Contact(name, type, number));
        System.out.println("Success: Contact added successfully.");
    }

    static void searchByName() {
        System.out.print("Enter name to search: ");
        String searchTxt = input.nextLine().toLowerCase();
        boolean found = false;
        for (Contact c : contacts) {
            String contactName = c.name.toLowerCase();
            if (contactName.contains(searchTxt) ||
                    contactName.replace('a', 'e').contains(searchTxt.replace('a', 'e'))) {
                System.out.println(c.name + " | " + c.type + " | " + c.numbers);
                found = true;
            }
        }
        if (!found) System.out.println("Not found.");
    }

    static void searchByNumber() {
        System.out.print("Enter number to search: ");
        String number = input.nextLine();
        boolean found = false;
        for (Contact c : contacts) {
            if (c.numbers.contains(number)) {
                System.out.println(c.name + " | " + c.type + " | " + c.numbers);
                found = true;
            }
        }
        if (!found) System.out.println("Not found.");
    }

    static void deleteByName() {
        System.out.print("Enter name to delete: ");
        String name = input.nextLine();
        int initialSize = contacts.size();
        contacts.removeIf(c -> c.name.equalsIgnoreCase(name));
        int deletedCount = initialSize - contacts.size();
        if (deletedCount > 0) {
            System.out.println("Success: " + deletedCount + " contact(s) deleted.");
        } else {
            System.out.println("Not found.");
        }
    }

    static void deleteByNumber() {
        System.out.print("Enter number to delete: ");
        String number = input.nextLine();
        boolean removed = false;
        for (int i = 0; i < contacts.size(); i++) {
            Contact c = contacts.get(i);
            if (c.numbers.contains(number)) {
                if (c.numbers.size() > 1) {
                    c.numbers.remove(number);
                } else {
                    contacts.remove(i);
                }
                removed = true;
                break;
            }
        }
        if (removed) {
            System.out.println("Success: Contact/Number deleted successfully.");
        } else {
            System.out.println("Not found.");
        }
    }

    static void printAllContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts stored.");
            return;
        }
        for (Contact c : contacts) {
            System.out.println("(" + c.name + ", " + c.type + ", " + c.numbers + ")");
        }
    }
}