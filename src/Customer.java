/**
 * Customer class represents a loan applicant
 */
public class Customer {
    private int customerId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private double annualIncome;
    private int creditScore;
    private double existingLiabilities;
    private String employmentStatus;
    private int yearsOfEmployment;

    public Customer(int customerId, String firstName, String lastName, String email,
                   String phone, double annualIncome, int creditScore,
                   double existingLiabilities, String employmentStatus, int yearsOfEmployment) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.annualIncome = annualIncome;
        this.creditScore = creditScore;
        this.existingLiabilities = existingLiabilities;
        this.employmentStatus = employmentStatus;
        this.yearsOfEmployment = yearsOfEmployment;
    }

    // Getters and Setters
    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public double getAnnualIncome() { return annualIncome; }
    public void setAnnualIncome(double annualIncome) { this.annualIncome = annualIncome; }

    public int getCreditScore() { return creditScore; }
    public void setCreditScore(int creditScore) { this.creditScore = creditScore; }

    public double getExistingLiabilities() { return existingLiabilities; }
    public void setExistingLiabilities(double existingLiabilities) { this.existingLiabilities = existingLiabilities; }

    public String getEmploymentStatus() { return employmentStatus; }
    public void setEmploymentStatus(String employmentStatus) { this.employmentStatus = employmentStatus; }

    public int getYearsOfEmployment() { return yearsOfEmployment; }
    public void setYearsOfEmployment(int yearsOfEmployment) { this.yearsOfEmployment = yearsOfEmployment; }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId=" + customerId +
                ", fullName='" + getFullName() + '\'' +
                ", annualIncome=" + annualIncome +
                ", creditScore=" + creditScore +
                ", existingLiabilities=" + existingLiabilities +
                '}';
    }
}
