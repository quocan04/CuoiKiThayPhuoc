package persistence;

import java.util.List;

public interface ProductDAOGateway {
    List<ProductDTO> getAll();           // Đọc tất cả
    ProductDTO getById(String id);       // Đọc 1 sản phẩm
    void insert(ProductDTO dto);         // Thêm mới
    void update(ProductDTO dto);         // Cập nhật
    void delete(String id);              // Xóa
}