package controller;

import model.*;
import view.*;

public class ContactController {
    private ContactModel model;
    private ContactView view;

    public ContactController(ContactModel model, ContactView view) {
        this.model = model;
        this.view = view;
    }

    public void addContact(String name, String phone, String email, String address) {
        model.addContact(new Contact(name, phone, email, address));
        view.displayMessage("Contact added successfully!");
    }

    public void editContact(int index, String name, String phone, String email, String address) {
        model.editContact(index, new Contact(name, phone, email, address));
        view.displayMessage("Contact updated successfully!");
    }

    public void deleteContact(int index) {
        model.deleteContact(index);
        view.displayMessage("Contact deleted successfully!");
    }

    public void searchByName(String name) {
        view.displayContacts(model.searchByName(name));
    }

    public void searchByPhone(String phone) {
        view.displayContacts(model.searchByPhone(phone));
    }

    public void searchByEmail(String email) {
        view.displayContacts(model.searchByEmail(email));
    }

    public void sortByName() {
        view.displayContacts(model.getContactsSortedByName());
    }

    public void sortByPhone() {
        view.displayContacts(model.getContactsSortedByPhone());
    }

    public void sortByEmail() {
        view.displayContacts(model.getContactsSortedByEmail());
    }

    public void showAllContacts() {
        view.displayContacts(model.getContacts());
    }
}

