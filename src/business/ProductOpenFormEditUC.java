package business;

import persistence.ProductDAOGateway;
import persistence.ProductDTO;

public class ProductOpenFormEditUC {
    private final ProductDAOGateway productDAO;

    public ProductOpenFormEditUC(ProductDAOGateway productDAO) {
        this.productDAO = productDAO;
    }

    public ProductDTO openProductForEdit(String productId) {
        return productDAO.getById(productId);
    }
}
