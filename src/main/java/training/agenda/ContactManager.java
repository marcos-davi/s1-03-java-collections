package training.agenda;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ContactManager {

    private static final String FILE_TO_WRITE = "Contactos.txt";

    public void addContact(String name, String phoneNumber)
            throws IOException {
        if (name == null || name.isBlank()) {
            return;
        }
        if (phoneNumber == null || phoneNumber.isBlank()) {
            return;
        }
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_TO_WRITE, true))) {
            writer.write(name + "; " + phoneNumber);
            writer.newLine();

        }
    }

    public List<Contact> getAllContacts() throws IOException {
        List<String> allContacts = Files.readAllLines(
                Path.of(FILE_TO_WRITE)
        );
        List<Contact> contacts = new ArrayList<>();
        for (String contact : allContacts) {
            String[] parts = contact.split(";", 2);
            if (parts.length != 2) {
                continue;
            }
            String name = parts[0].trim();
            String phoneNumber = parts[1].trim();
            contacts.add(new Contact(name, phoneNumber));
        }
        return contacts;
    }

    public Contact findContact(String name) throws IOException {
        if (name == null || name.isBlank()) {
            return null;
        }
        List<Contact> contacts = getAllContacts();
        for (Contact contact : contacts) {
            if (name.equalsIgnoreCase(contact.getName())) {
                return contact;
            }
        }
        return null;
    }
}



