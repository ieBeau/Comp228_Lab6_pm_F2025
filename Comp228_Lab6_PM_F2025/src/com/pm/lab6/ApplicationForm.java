package com.pm.lab6;

public class ApplicationForm {

    private String firstName;
    private String lastName;
    private String email;
    private String website;
    private String position;
    private String salary;
    private String startDate;
    private String phone;
    private String fax;
    private String relocate;
    private String previousCompany;
    private String comments;

    public ApplicationForm() {}

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getWebsite() { return website; }
    public String getPosition() { return position; }
    public String getSalary() { return salary; }
    public String getStartDate() { return startDate; }
    public String getPhone() { return phone; }
    public String getFax() { return fax; }
    public String getRelocate() { return relocate; }
    public String getPreviousCompany() { return previousCompany; }
    public String getComments() { return comments; }
        
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setEmail(String email) { this.email = email; }
    public void setWebsite(String website) { this.website = website; }
    public void setPosition(String position) { this.position = position; }
    public void setSalary(String salary) { this.salary = salary; }
    public void setStartDate(String startDate) { this.startDate = startDate; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setFax(String fax) { this.fax = fax; }
    public void setRelocate(String relocate) { this.relocate = relocate; }
    public void setPreviousCompany(String previousCompany) { this.previousCompany = previousCompany; }
    public void setComments(String comments) { this.comments = comments; }
}
