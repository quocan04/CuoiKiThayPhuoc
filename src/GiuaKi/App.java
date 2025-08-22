package GiuaKi;

import business.*;
import persistence.ProductDAO;
import persistence.ProductDAOGateway;
import presentation.*;

public class App {
    public static void main(String[] args) {
        try {
            // === Tầng persistence (DAO) ===
            ProductDAOGateway dao = new ProductDAO();

            // === Tầng use case ===
            ProductOpenFormEditUC openUC = new ProductOpenFormEditUC(dao); // lấy dữ liệu
            ProductUpdateUseCase updateUC = new ProductUpdateUseCase(dao); // cập nhật dữ liệu
            EditFormLauncher editLauncher = new EditFormLauncher(updateUC); // tạo UI sửa

            FormMainUseCase mainUseCase = new FormMainUseCase(openUC, editLauncher);
            ProductListUseCase listUseCase = new ProductListUseCase((ProductDAO) dao);

            // === Tầng presentation ===
            ProductListUI listUI = new ProductListUI();
            ProductListController listController = new ProductListController(listUI, listUseCase);

            FormMainUI mainUI = new FormMainUI();
            FormMainController mainController = new FormMainController(mainUI, mainUseCase, listUI);

            // Nhúng bảng vào giao diện chính
            mainUI.add(listUI, java.awt.BorderLayout.CENTER);

            // Hiển thị
            mainUI.setVisible(true);
            listController.loadProductList();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
