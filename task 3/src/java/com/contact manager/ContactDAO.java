package com.contactmanager.dao;

import com.contactmanager.model.Contact;

import java.util.List;

public interface ContactDAO {

    void addContact(Contact contact);

    List<Contact> getAllContacts();

    List<Contact> searchContacts(String keyword);
}