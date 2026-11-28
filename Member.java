
package com.library;

public class Member {

    private int memberId;
    private String name;
    private String email;
    private String phone;

    // Default constructor
    public Member() {
    }

    // Parameterized constructor
    public Member(int memberId, String name,
                  String email, String phone) {

        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Getter and setter methods

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Display member details
    @Override
    public String toString() {

        return "Member ID: " + memberId
                + "\nName: " + name
                + "\nEmail: " + email
                + "\nPhone: " + phone;
    }
}
