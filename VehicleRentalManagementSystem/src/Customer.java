package src;

public class Customer {
    private String customerId;
    private String name;
    private String phone;
    private String email;

    public Customer(String customerId, String name, String phone, String email) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return String.format("[%s] %s | Phone: %s | Email: %s",
                customerId, name, phone, email);
    }

    public String toFileString() {
        return String.join("|", customerId, name, phone, email);
    }
}
