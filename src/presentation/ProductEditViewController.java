package presentation;

import business.ProductEditModel;
import business.ProductEditUseCase;
import persistence.ProductDTO;

import javax.swing.JDialog;

public class ProductEditViewController {
    private final ProductEditUseCase editUseCase;

    public ProductEditViewController(ProductEditUseCase editUseCase) {
        this.editUseCase = editUseCase;
    }

    public ProductEditViewController(ProductEditUseCase editUseCase, ProductEditModel model, ProductDTO dto) {
        this.editUseCase = editUseCase;
    }

    public void handleSaveClick(String name, String priceText, String quantityText, String type, JDialog dialog, ProductDTO product) {
        boolean success = editUseCase.updateProduct(name, priceText, quantityText, type, product);
        if (success) {
            dialog.dispose();
        }
    }

    public ProductDTO loadProduct(String id) {
        return editUseCase.getProductById(id);
    }

    // Hàm mới thêm để lưu thay đổi
    public void saveChanges(String id, String name, int quantity, double price, String type) {
        ProductDTO product = editUseCase.getProductById(id);
        if (product == null) {
            // Có thể thêm xử lý thông báo lỗi nếu cần
            System.out.println("Không tìm thấy sản phẩm với ID: " + id);
            return;
        }
        // Gọi updateProduct của use case, chuyển quantity, price thành String theo hàm updateProduct hiện tại
        boolean success = editUseCase.updateProduct(
            name, 
            String.valueOf(price), 
            String.valueOf(quantity), 
            type, 
            product
        );
        if (success) {
            System.out.println("Cập nhật sản phẩm thành công!");
        } else {
            System.out.println("Cập nhật sản phẩm thất bại!");
        }
    }
}
