package com.contact.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.contact.model.Contact;
import com.contact.util.DBConnection;

public class ContactDAO {
	

	// CHECK DUPLICATE CONTACT FOR THE SAME USER
	public boolean isDuplicateContact(String phone, String email, int userId)
	        throws java.sql.SQLException {

	    String sql = "SELECT COUNT(*) FROM contacts "
	            + "WHERE user_id = ? "
	            + "AND (phone = ? "
	            + "OR (? <> '' AND LOWER(email) = LOWER(?)))";

	    try (Connection con = DBConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setInt(1, userId);
	        ps.setString(2, phone);
	        ps.setString(3, email);
	        ps.setString(4, email);

	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                return rs.getInt(1) > 0;
	            }
	        }
	    }

	    return false;
	}


    // 1. ADD CONTACT
    public boolean addContact(Contact c, int userId) {

        String sql = "INSERT INTO contacts "
                + "(name, phone, email, contact_type, address, user_id) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setString(2, c.getPhone());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getContactType());
            ps.setString(5, c.getAddress());
            ps.setInt(6, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // 2. VIEW ALL CONTACTS
    public List<Contact> getAllContacts(int userId) {

        List<Contact> list = new ArrayList<>();

        String sql = "SELECT * FROM contacts WHERE user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Contact c = new Contact();

                    c.setId(rs.getInt("id"));
                    c.setName(rs.getString("name"));
                    c.setPhone(rs.getString("phone"));
                    c.setEmail(rs.getString("email"));
                    c.setContactType(rs.getString("contact_type"));
                    c.setAddress(rs.getString("address"));

                    list.add(c);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 3. GET CONTACT BY ID
    public Contact getContactById(int id, int userId) {

        Contact c = null;

        String sql = "SELECT * FROM contacts WHERE id = ? AND user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setInt(2, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    c = new Contact();

                    c.setId(rs.getInt("id"));
                    c.setName(rs.getString("name"));
                    c.setPhone(rs.getString("phone"));
                    c.setEmail(rs.getString("email"));
                    c.setContactType(rs.getString("contact_type"));
                    c.setAddress(rs.getString("address"));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return c;
    }

    // 4. UPDATE CONTACT
    public boolean updateContact(Contact c, int userId) {

        String sql = "UPDATE contacts SET name=?, phone=?, "
                + "email=?, contact_type=?, address=? "
                + "WHERE id=? AND user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setString(2, c.getPhone());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getContactType());
            ps.setString(5, c.getAddress());
            ps.setInt(6, c.getId());
            ps.setInt(7, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // 5. DELETE CONTACT
    public boolean deleteContact(int id, int userId) {

        String sql = "DELETE FROM contacts WHERE id=? AND user_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setInt(2, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // 6. SEARCH CONTACT
    public List<Contact> searchContacts(String keyword, int userId) {

        List<Contact> list = new ArrayList<>();

        String sql = "SELECT * FROM contacts WHERE user_id=? AND "
                + "(name LIKE ? OR phone LIKE ? OR email LIKE ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String search = "%" + keyword + "%";

            ps.setInt(1, userId);
            ps.setString(2, search);
            ps.setString(3, search);
            ps.setString(4, search);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Contact c = new Contact();

                    c.setId(rs.getInt("id"));
                    c.setName(rs.getString("name"));
                    c.setPhone(rs.getString("phone"));
                    c.setEmail(rs.getString("email"));
                    c.setContactType(rs.getString("contact_type"));
                    c.setAddress(rs.getString("address"));

                    list.add(c);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
