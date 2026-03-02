package service;
import model.Customer;
import repository.CustomerRepository;

public class CustomerService{
    private CustomerRepository repository;

    public CustomerService(CustomerRepository repository){
        this.repository = repository;
    }

    public void registerCustomer(int id, String name){
        Customer customer = new Customer(id, name);
        repository.save(customer);
    }
}
