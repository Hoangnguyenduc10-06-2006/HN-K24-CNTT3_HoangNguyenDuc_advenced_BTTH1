import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        ProductManager listProduct = new ProductManager();
        int choice ;

        do {
            System.out.println("========= PRODUCT MANAGEMENT SYSTEM =========\n" +
                    "1. Thêm sản phẩm mới\n" +
                    "2. Hiển thị danh sách sản phẩm\n" +
                    "3. Cập nhật số lượng theo ID\n" +
                    "4. Xóa sản phẩm đã hết hàng\n" +
                    "5. Thoát chương trình\n" +
                    "=============================================\n"+"lựa chọn của bạn:");
            choice =Integer.parseInt(sc.nextLine());
            try {

                switch (choice) {

                    case 1:
                        System.out.print("ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Tên: ");
                        String name = sc.nextLine();

                        System.out.print("Giá: ");
                        double price = Double.parseDouble(sc.nextLine());

                        System.out.print("Số lượng: ");
                        int quantity = Integer.parseInt(sc.nextLine());

                        System.out.print("danh mục: ");
                        String category = sc.nextLine();

                        Product product = new Product(id, name, price, quantity, category);

                        listProduct.addProduct(product);

                        System.out.println("Thêm sản phẩm thành công!");
                        break;

                    case 2:
                        listProduct.displayProducts();
                        break;

                    case 3:
                        System.out.print("Nhập ID cần cập nhật: ");
                        int updateId = Integer.parseInt(sc.nextLine());

                        System.out.print("Nhập số lượng mới: ");
                        int newQuantity = Integer.parseInt(sc.nextLine());

                        listProduct.updateQuantity(updateId, newQuantity);

                        System.out.println("Cập nhật thành công!");
                        break;

                    case 4:
                        listProduct.delete();
                        break;

                    case 5:
                        System.out.println("Thoát chương trình!");
                        break;

                    default:
                        System.out.println("Lựa chọn không hợp lệ!");

                }

            } catch (InvalidProductException e) {
                System.err.println(e.getMessage());
            } catch (Exception e) {
                System.err.println("Dữ liệu nhập không hợp lệ!");
            }
        }while (choice !=5);

    }
}