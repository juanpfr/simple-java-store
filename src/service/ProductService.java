package service;
import model.Product;
import repository.ProductRepository;
import java.util.ArrayList;
import java.util.List;

public class ProductService{
    private ProductRepository repository;

    public ProductService(ProductRepository repository){
        this.repository = repository;
    }

    public void registerProduct(int id, String name, double price){
        Product product = new Product(id, name, price);
        repository.save(product);
    }

    public void registerProductTemporaryList(Product product){
        List<Product> products = new ArrayList<>();
        products.add(product);
    }
}
