package com.joysistvi.s13.activity;

public class UserAccount {
    private String firstName;
    private String middleName;
    private String lastName;
    private String address;
    private String email;
    private String password;


    public UserAccount(String firstName, String middleName, String lastName, String address, String email, String password) {
        this.password = password;
        this.email = email;
        this.address = address;
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;

        setEmail(this.email);
        setPassword(this.password);
    }

    // SETTERS HERE - SETTERS HERE - SETTERS HERE - SETTERS HERE
    public void setAddress(String address) {
        this.address = address;
    }

    public void setEmail(String email) {
        if (email.contains("@")) {
            this.email = email;
        } else {
            this.email = null;
        }

    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public void setPassword(String password) {
        if (password.length() > 8) {
            this.password = password;
        } else {
            this.password = null;
        }

    }


    // GETTERS HERE - GETTERS HERE - GETTERS HERE - GETTERS HERE
    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public String getPassword() {
        return password;
    }

    @Override
    public String toString() {
        if (email == null && password == null) {
            return "Invalid email format." + "\n"
                    + "Password must be longer than 8 characters." + "\n"
                    + "\n"
                    + "=== Account Details ===" + "\n"
                    + "Full Name: " + firstName + " " + middleName + " " + lastName + "\n"
                    + "Email: " + email + "\n"
                    + "Address: " + address;
        } else if (password == null){
            return "Password must be longer than 8 characters." + "\n"
                    + "\n"
                    + "=== Account Details ===" + "\n"
                    + "Full Name: " + firstName + " " + middleName + " " + lastName + "\n"
                    + "Email: " + email + "\n"
                    + "Address: " + address;
        } else if (email == null) {
            return "Invalid email format." + "\n"
                    + "\n"
                    + "=== Account Details ===" + "\n"
                    + "Full Name: " + firstName + " " + middleName + " " + lastName + "\n"
                    + "Email: " + email + "\n"
                    + "Address: " + address;
        } else {
            return  "\n"
                    + "=== Account Details ===" + "\n"
                    + "Full Name: " + firstName + " " + middleName + " " + lastName + "\n"
                    + "Email: " + email + "\n"
                    + "Address: " + address;
        }

        }

}
