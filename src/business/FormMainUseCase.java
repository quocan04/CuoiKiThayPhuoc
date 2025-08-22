
package business;

import persistence.ProductDTO;



public class FormMainUseCase {
    private final ProductOpenFormEditUC openEditUC;
    private final ProductEditFormLauncher launcher;

    public FormMainUseCase(ProductOpenFormEditUC openEditUC, ProductEditFormLauncher launcher) {
        this.openEditUC = openEditUC;
        this.launcher = launcher;
    }

    public void openAddForm() {
    }

    public void openEditForm(String productId) {
        ProductDTO dto = openEditUC.openProductForEdit(productId);
        launcher.launch(dto); // <-- dùng interface
    }

    public void deleteProduct(String productId) {
        
    }

    public void showTotalQuantity() {
       
    }

    public void showExpiringSoonProducts() {
   
    }

    public void printProductList() {
        
    }

    public void calculateAverageForElectronics() {
        
    }
}
