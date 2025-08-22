package presentation;

import business.ProductListUseCase;
import persistence.ProductDTO;

import java.util.List;

/**
 * ProductListController chịu trách nhiệm điều khiển giao diện danh sách sản phẩm.
 * Nhận dữ liệu từ UseCase và cập nhật lên UI.
 */
public class ProductListController {
    private final ProductListUI ui;
    private final ProductListUseCase useCase;

    public ProductListController(ProductListUI ui, ProductListUseCase useCase) {
        this.ui = ui;
        this.useCase = useCase;
    }

    /** Gọi để load dữ liệu sản phẩm ban đầu hoặc khi cần refresh */
    public void loadProductList() {
        List<ProductDTO> productList = useCase.getAllProducts();

        // Chuyển dữ liệu sang dạng table (Object[][])
        String[] columns = { "Mã hàng", "Tên hàng", "Số lượng", "Đơn giá", "Loại hàng" };
        Object[][] data = new Object[productList.size()][columns.length];

        for (int i = 0; i < productList.size(); i++) {
            ProductDTO p = productList.get(i);
            data[i][0] = p.getId();
            data[i][1] = p.getName();
            data[i][2] = p.getQuantity();
            data[i][3] = p.getPrice();
            data[i][4] = p.getType();  // hoặc dùng p.getClass().getSimpleName() nếu muốn hiện đúng class con
        }
        ui.setTableData(data, columns);
    }
}
