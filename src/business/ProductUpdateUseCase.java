package business;

import persistence.ProductDAOGateway;
import persistence.ProductDTO;

public class ProductUpdateUseCase {
    private final ProductDAOGateway productDAO;

    public ProductUpdateUseCase(ProductDAOGateway productDAO) {
        this.productDAO = productDAO;
    }

    public void update(ProductDTO product) {
        productDAO.update(product);
    }

    public ProductDAOGateway getDAO() {
        return productDAO;
    }
}
