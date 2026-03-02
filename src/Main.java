import model.Product;
import repository.CustomerRepository;
import repository.OrderRepository;
import repository.ProductRepository;
import service.CustomerService;
import service.OrderService;
import service.ProductService;
import java.util.ArrayList;
import java.util.List;

public class Main{
    public static void main(String[] args){
        // Repository's
        CustomerRepository customerRepository = new CustomerRepository();
        ProductRepository productRepository = new ProductRepository();
        OrderRepository orderRepository = new OrderRepository();

        // Service's
        CustomerService customerService = new CustomerService(customerRepository);
        ProductService productService = new ProductService(productRepository);
        OrderService orderService = new OrderService(orderRepository);

        // Exec
        customerService.registerCustomer(1, "Gustavo");
        productService.registerProduct(1, "Banana", 3.99);
        productService.registerProduct(2, "Maçã", 5.99);
        productService.registerProduct(3, "Batata", 1.39);
        List<Product> products = new ArrayList<>();
        products.add(productRepository.findById(1));
        products.add(productRepository.findById(2));
        products.add(productRepository.findById(3));
        orderService.registerOrder(1, customerRepository.findById(1), products);
    }
}