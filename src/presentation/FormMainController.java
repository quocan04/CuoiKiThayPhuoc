
package presentation;

import javax.swing.JOptionPane;

import business.FormMainUseCase;

public class FormMainController {
    private final FormMainUI ui;
    private final FormMainUseCase useCase;
    private final ProductListUI listUI;

    public FormMainController(FormMainUI ui, FormMainUseCase useCase, ProductListUI listUI) {
        this.ui = ui;
        this.useCase = useCase;
        this.listUI = listUI;
        this.ui.bind(this);
    }
    public void handleAdd() {
        useCase.openAddForm();
    }

    public void handleEdit() {
        String selectedId = listUI.getSelectedRowId(); 
        if (selectedId != null) {
            useCase.openEditForm(selectedId);
        } else {
            JOptionPane.showMessageDialog(null, "Vui lòng chọn một sản phẩm để sửa!", "Chưa chọn dòng", JOptionPane.WARNING_MESSAGE);
        }
    }

    public void handleDelete(String productId) {
        if (productId != null) useCase.deleteProduct(productId);
    }

    public void handleTotalQuantity() {
        useCase.showTotalQuantity();
    }

    public void handleExpiringSoon() {
        useCase.showExpiringSoonProducts();
    }

    public void handlePrintList() {
        useCase.printProductList();
    }

    public void handleAverageForElectronics() {
        useCase.calculateAverageForElectronics();
    }
}
