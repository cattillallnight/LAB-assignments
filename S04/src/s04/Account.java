/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s04;

/**
 * S04 - A login function uses MD5 encryption for passwords
 *
 * @author QUYENTTTCE200993
 */
public class Account {

    private String username, passwordHash, name, phone, email, address, dob;

    /**
     * The constructor.
     *
     * @param username account username
     * @param passwordHash hashed password
     * @param name full name
     * @param phone phone number
     * @param email email address
     * @param address home address
     * @param dob date of birth
     */
    public Account(String username, String passwordHash, String name, String phone, String email, String address, String dob) {
        this.username = username;
        this.passwordHash = passwordHash;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
        this.dob = dob;
    }

    /**
     * Gets the username
     *
     * @return username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Sets the username
     *
     * @param username new username
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Gets the password hash
     *
     * @return password hash
     */
    public String getPasswordHash() {
        return passwordHash;
    }

    /**
     * Sets the password hash
     *
     * @param passwordHash new password hash
     */
    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    /**
     * Gets the name
     *
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name
     *
     * @param name new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the phone number
     *
     * @return phone number
     */
    public String getPhone() {
        return phone;
    }

    /**
     * Sets the phone number
     *
     * @param phone new phone number
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

    /**
     * Gets the email address
     *
     * @return email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets the email address
     *
     * @param email new email
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Gets the address
     *
     * @return address
     */
    public String getAddress() {
        return address;
    }

    /**
     * Sets the address
     *
     * @param address new address
     */
    public void setAddress(String address) {
        this.address = address;
    }

    /**
     * Gets the date of birth
     *
     * @return date of birth
     */
    public String getDob() {
        return dob;
    }

    /**
     * Sets the date of birth
     *
     * @param dob new date of birth
     */
    public void setDob(String dob) {
        this.dob = dob;
    }
}
