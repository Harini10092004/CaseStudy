package services;

import entities.Product;
import java.util.*;

public class ProductService {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) { products.add(product); }
    public void removeProduct(int productId) { products.removeIf(p -> p.getProductId() == productId); }
    public List<Product> getAllProducts() { return products; }
    public Product findById(int id) {
        return products.stream().filter(p -> p.getProductId() == id).findFirst().orElse(null);
    }
}
