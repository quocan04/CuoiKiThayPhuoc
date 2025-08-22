package business;




import persistence.ProductDTO;

public class ProductEditUseCase {
    private final ProductUpdateUseCase updater;
    private final ProductEditModel model;

    public ProductEditUseCase(ProductUpdateUseCase updater, ProductEditModel model) {
        this.updater = updater;
        this.model = model;
    }

    public boolean updateProduct(String name, String priceText, String quantityText, String type, ProductDTO product) {
        try {
            product.setName(name);
            product.setPrice(Double.parseDouble(priceText));
            product.setQuantity(Integer.parseInt(quantityText));
            product.setType(type);

            updater.update(product);
            model.setMessage("Cập nhật sản phẩm thành công!");
            return true;
        } catch (NumberFormatException e) {
            model.setMessage("Lỗi định dạng số!");
            return false;
        }
    }

    public ProductDTO getProductById(String id) {
        return updater.getDAO().getById(id);  // nếu cần
    }
}
