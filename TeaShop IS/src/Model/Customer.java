package Model;

public class Customer {
    private String customerId;
    private String fullName;
    private String email;
    private boolean isVipMember;

    public Customer(String customerId, String fullName, String email, boolean isVipMember) {
        this.customerId = customerId;
        this.fullName = fullName;
        this.email = email;
        this.isVipMember = isVipMember;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public boolean isVipMember() {
        return isVipMember;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setVipMember(boolean vipMember) {
        isVipMember = vipMember;
    }
}
