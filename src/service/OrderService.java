package service;
import exception.OrderProductListIsEmptyException;
import exception.OrderWithoutCustomerException;
import model.Customer;
import model.Order;
import model.Product;
import repository.OrderRepository;
import java.util.List;

public class OrderService{
    private OrderRepository repository;

    public OrderService(OrderRepository repository){
        this.repository = repository;
    }

    public void registerOrder(int id, Customer customer, List<Product> products){
        if(customer == null){
            throw new OrderWithoutCustomerException("Campo cliente vazio 👌");
        }
        if(products.isEmpty()){
            throw new OrderProductListIsEmptyException("Lista de produtos vazia 😭");
        }

        Order order = new Order(id, customer, products);
        repository.save(order);

    }
}