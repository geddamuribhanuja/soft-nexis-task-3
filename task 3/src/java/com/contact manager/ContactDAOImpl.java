package com.contactmanager.dao;

import com.contactmanager.model.Contact;
import com.contactmanager.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ContactDAOImpl implements ContactDAO {

    @Override
    public void addContact(Contact contact) {

        try {

            Connection conn = DBUtil.getConnection();

            String sql =
                    "INSERT INTO contacts(name,email,phone) VALUES(?,?,?)";

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1, contact.getName());
            stmt.setString(2, contact.getEmail());
            stmt.setString(3, contact.getPhone());

            stmt.executeUpdate();

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Contact> getAllContacts() {

        List<Contact> list = new ArrayList<>();

        try {

            Connection conn = DBUtil.getConnection();

            String sql = "SELECT * FROM contacts";

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Contact c = new Contact();

                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                c.setEmail(rs.getString("email"));
                c.setPhone(rs.getString("phone"));

                list.add(c);
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public List<Contact> searchContacts(String keyword) {

        List<Contact> list = new ArrayList<>();

        try {

            Connection conn = DBUtil.getConnection();

            String sql =
                    "SELECT * FROM contacts WHERE name LIKE ? OR email LIKE ?";

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1, "%" + keyword + "%");
            stmt.setString(2, "%" + keyword + "%");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                Contact c = new Contact();

                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));
                c.setEmail(rs.getString("email"));
                c.setPhone(rs.getString("phone"));

                list.add(c);
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}