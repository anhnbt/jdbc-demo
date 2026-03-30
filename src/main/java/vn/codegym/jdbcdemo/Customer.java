package vn.codegym.jdbcdemo;

/**
 * Author: WanBi
 * Email : anhnbt.it@gmail.com
 */
public class Customer {
    private int id;
    private String name;
    private String phone;
    private String city;
    private String country;

    public Customer(int customerId, String customerName, String phone, String city, String country) {
        this.id = customerId;
        this.name = customerName;
        this.phone = phone;
        this.city = city;
        this.country = country;   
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

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}
