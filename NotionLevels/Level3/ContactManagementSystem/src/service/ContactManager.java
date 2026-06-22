package service;

import exception.ContactNotFoundException;
import exception.DuplicateContactException;
import model.Contact;

import java.util.*;

public class ContactManager {

    private List<Contact> contacts;
    private Set<String> phoneNumbers;
    private Map<String, Contact> contactMap;
    private Queue<Contact> recentContacts;

    public ContactManager() {
        contacts = new ArrayList<>();
        phoneNumbers = new HashSet<>();
        contactMap = new HashMap<>();
        recentContacts = new LinkedList<>();
    }

    // Add Contact
    public void addContact(Contact contact)
            throws DuplicateContactException {

        if (phoneNumbers.contains(contact.getPhoneNumber())) {
            throw new DuplicateContactException(
                    "Phone number already exists!"
            );
        }

        contacts.add(contact);
        phoneNumbers.add(contact.getPhoneNumber());
        contactMap.put(contact.getName(), contact);

        System.out.println("Contact added successfully.");
    }

    // View All Contacts
    public void viewAllContacts() {

        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }

        for (Contact contact : contacts) {
            System.out.println(contact);
            System.out.println("----------------------");
        }
    }

    // Search Contact
    public Contact searchContact(String name)
            throws ContactNotFoundException {

        Contact contact = contactMap.get(name);

        if (contact == null) {
            throw new ContactNotFoundException("Contact not found!");
        }

        recentContacts.offer(contact);

        return contact;
    }

    // Delete Contact
    public void deleteContact(String name)
            throws ContactNotFoundException {

        Contact contact = contactMap.get(name);

        if (contact == null) {
            throw new ContactNotFoundException("Contact not found!");
        }

        contacts.remove(contact);
        phoneNumbers.remove(contact.getPhoneNumber());
        contactMap.remove(name);

        System.out.println("Contact deleted successfully.");
    }

    // Update Contact
    public void updateContact(
            String oldName,
            String newName,
            String newPhone,
            String newEmail)
            throws ContactNotFoundException,
            DuplicateContactException {

        Contact contact = contactMap.get(oldName);

        if (contact == null) {
            throw new ContactNotFoundException("Contact not found!");
        }

        if (!contact.getPhoneNumber().equals(newPhone)
                && phoneNumbers.contains(newPhone)) {

            throw new DuplicateContactException("Phone number already exists!");
        }

        phoneNumbers.remove(contact.getPhoneNumber());

        contact.setName(newName);
        contact.setPhoneNumber(newPhone);
        contact.setEmail(newEmail);

        phoneNumbers.add(newPhone);

        contactMap.remove(oldName);
        contactMap.put(newName, contact);

        System.out.println("Contact updated successfully.");
    }

    // Recently Viewed Contacts
    public void viewRecentContacts() {

        if (recentContacts.isEmpty()) {
            System.out.println("No recently viewed contacts.");
            return;
        }

        System.out.println("Recently Viewed Contacts:");

        for (Contact contact : recentContacts) {
            System.out.println(contact.getName());
        }
    }

    // Getter for Serialization
    public List<Contact> getContacts() {
        return contacts;
    }

    // Setter for Deserialization
    public void setContacts(List<Contact> contacts) {

        this.contacts = contacts;

        phoneNumbers.clear();
        contactMap.clear();

        for (Contact contact : contacts) {

            phoneNumbers.add(contact.getPhoneNumber());

            contactMap.put(contact.getName(), contact);
        }
    }
}