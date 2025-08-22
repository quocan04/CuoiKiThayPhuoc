package business;

import persistence.ProductDAO;
import persistence.ProductDTO;
import java.util.List;

public class ProductListUseCase {
    private final ProductDAO dao;

    public ProductListUseCase(ProductDAO dao) {
        this.dao = dao;
    }

    public List<ProductDTO> getAllProducts() {
        return dao.getAll();
    }
}
