package org.example.models.request;

import org.example.models.common.Address;

public class UserRequest {
    private String firstName; // JSON: first_name (required, maxLength: 40)
    private String lastName;  // JSON: last_name (required, maxLength: 20)
    private Address address;
    private String phone;     // maxLength: 24
    private String dob;       // yyyy-MM-dd (between 18 and 75 years ago)
    private String password;  // required, minLength: 8, upper+lower+number+symbol
    private String email;     // required, email format, maxLength: 256

    public UserRequest() {
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
