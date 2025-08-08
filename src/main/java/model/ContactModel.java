package model;

import java.util.*;

public class ContactModel {
    private List<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    public void editContact(int index, Contact contact) {
        contacts.set(index, contact);
    }

    public void deleteContact(int index) {
        contacts.remove(index);
    }

    public List<Contact> searchByName(String name) {
        List<Contact> result = new ArrayList<>();
        for (Contact c : contacts) {
            if (c.getName().equalsIgnoreCase(name)) result.add(c);
        }
        return result;
    }

    public List<Contact> searchByPhone(String phone) {
        List<Contact> result = new ArrayList<>();
        for (Contact c : contacts) {
            if (c.getPhone().equals(phone)) result.add(c);
        }
        return result;
    }

    public List<Contact> searchByEmail(String email) {
        List<Contact> result = new ArrayList<>();
        for (Contact c : contacts) {
            if (c.getEmail().equalsIgnoreCase(email)) result.add(c);
        }
        return result;
    }

    public List<Contact> getContactsSortedByName() {
        List<Contact> sorted = new ArrayList<>(contacts);
        sorted.sort(Comparator.comparing(Contact::getName));
        return sorted;
    }

    public List<Contact> getContactsSortedByPhone() {
        List<Contact> sorted = new ArrayList<>(contacts);
        sorted.sort(Comparator.comparing(Contact::getPhone));
        return sorted;
    }

    public List<Contact> getContactsSortedByEmail() {
        List<Contact> sorted = new ArrayList<>(contacts);
        sorted.sort(Comparator.comparing(Contact::getEmail));
        return sorted;
    }

    public List<Contact> getContacts() {
        return contacts;
    }
}
