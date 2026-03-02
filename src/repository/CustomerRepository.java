package repository;
import java.util.ArrayList;
import model.Customer;

public class CustomerRepository{
    private ArrayList<Customer> customers = new ArrayList<>();

    public void save(Customer customer){
        customers.add(customer);
    }

    public ArrayList<Customer> findAll(){
        return customers;
    }

    public Customer findById(int id){
        for(Customer customer : customers){
            if(customer.getId() == id){
                return customer;
            }
        }
        return null;
    }
}
