package repository;
import model.Product;
import java.util.ArrayList;

public class ProductRepository{
    private ArrayList<Product> products = new ArrayList<>();

    public void save(Product product){
        products.add(product);
    }

    public ArrayList<Product> findAll(){
        return products;
    }

    public Product findById(int id){
        for(Product product: products){
            if(product.getId() == id){
                return product;
            }
        }
        return null;
    }
}