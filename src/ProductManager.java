import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class ProductManager {

    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) throws InvalidProductException {
        Predicate<Product> predicate = p -> p.getId() == product.getId();

        for(Product p : products){
            if(predicate.test(p)){
                throw new InvalidProductException("ID đã tồn tại");
            }
        }

        products.add(product);
    }

    public void displayProducts() {

        if (products.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }

        System.out.printf("ID | Tên | giá | số lượng | Danh mục |\n");

        products.forEach(System.out::println);
    }


    public void updateQuantity(int id, int newQuantity) throws InvalidProductException {

        Optional<Product> product = products.stream()
                .filter(p -> p.getId() == id)
                .findFirst();

        if (product.isPresent()) {
            product.get().setQuantity(newQuantity);
        } else {
            throw new InvalidProductException("Không tìm thấy sản phẩm!");
        }
    }


    public void delete() {

        products.removeIf(p -> p.getQuantity() == 0);

        System.out.println("Đã xóa các sản phẩm hết hàng.");
    }
}
