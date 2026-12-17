
package com.contact.model;

public class Contact {

    private int id;
    private String name;
    private String phone;
    private String email;
    private String contactType;
    private String address;

    public Contact() {
    }

    public Contact(int id, String name, String phone,
                   String email, String contactType,
                   String address) {

        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.contactType = contactType;
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContactType() {
        return contactType;
    }

    public void setContactType(String contactType) {
        this.contactType = contactType;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
