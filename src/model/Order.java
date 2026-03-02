package model;
import java.util.List;

public class Order{
    private int id;
    private Customer customer;
    private List<Product> products;

    public Order(int id, Customer customer, List<Product> products){
        if(id < 0){
            throw new IllegalArgumentException("Id inválido");
        }
        this.id = id;
        this.customer = customer;
        this.products = products;
    }

    public int getId(){
        return id;
    }

    public Customer getCustomer(){
        return customer;
    }

    public List<Product> getProducts(){
        return products;
    }
}