package business;

import persistence.ProductDAOGateway;
import persistence.ProductDTO;


/**
 * UseCase chịu trách nhiệm MỞ FORM sửa sản phẩm
 * Tuân thủ SRP: chỉ lo mở form, không xử lý logic sửa hay lấy dữ liệu.
 */
public class OpenFormUseCase {
    private final ProductDAOGateway productDAO;

    public OpenFormUseCase(ProductDAOGateway productDAO) {
        this.productDAO = productDAO;
    }

    public ProductDTO loadProduct(String productId) {
        if (productId == null || productId.isEmpty()) return null;
        return productDAO.getById(productId);
    }
}