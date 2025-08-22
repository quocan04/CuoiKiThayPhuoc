package presentation;

import javax.swing.JOptionPane;

import business.ProductEditFormLauncher;
import business.ProductEditModel;
import business.ProductEditUseCase;
import business.ProductUpdateUseCase;
import persistence.ProductDTO;

public class EditFormLauncher implements ProductEditFormLauncher {
    private final ProductUpdateUseCase updateUseCase;

    public EditFormLauncher(ProductUpdateUseCase updateUseCase) {
        this.updateUseCase = updateUseCase;
    }

    @Override
    public void launch(ProductDTO dto) {
        if (dto == null) {
            JOptionPane.showMessageDialog(null, "Không tìm thấy sản phẩm!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        ProductEditModel model = new ProductEditModel();
        ProductEditUseCase editUseCase = new ProductEditUseCase(updateUseCase, model);
        ProductEditUI ui = new ProductEditUI(editUseCase, model, dto);
        ui.setVisible(true);
    }
}
