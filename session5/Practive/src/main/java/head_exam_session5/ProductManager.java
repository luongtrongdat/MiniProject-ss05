package head_exam_session5;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductManager {

    private List<Product> products = new ArrayList<>();

    // create
    public void addProduct(Product p) throws InvalidProductException {

        boolean exists = products.stream()
                .anyMatch(product -> product.getId() == p.getId());

        if (exists) {
            throw new InvalidProductException("ID đã tồn tại!");
        }

        products.add(p);
    }

    // read
    public void displayProducts() {

        System.out.printf("%-5s %-15s %-10s %-10s %-15s\n",
                "ID", "Name", "Price", "Quantity", "Category");

        for (Product p : products) {
            System.out.printf("%-5d %-15s %-10.2f %-10d %-15s\n",
                    p.getId(),
                    p.getName(),
                    p.getPrice(),
                    p.getQuantity(),
                    p.getCategory());
        }
    }

    // Update
    public void updateQuantity(int id, int newQuantity) throws InvalidProductException {

        Optional<Product> product = products.stream()
                .filter(p -> p.getId() == id)
                .findFirst();

        if (!product.isPresent()) {
            throw new InvalidProductException("Không tìm thấy sản phẩm!");
        }

        product.get().setQuantity(newQuantity);
    }

    // Deleted
    public void removeOutOfStock() {

        products.removeIf(p -> p.getQuantity() == 0);
    }
}