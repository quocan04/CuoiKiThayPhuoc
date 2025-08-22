package presentation;

import javax.swing.*;

import business.ProductEditModel;
import business.ProductEditUseCase;
import persistence.ProductDTO;

import java.awt.*;
import java.text.SimpleDateFormat;

public class ProductEditUI extends JFrame implements MySubscriber {
    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtQuantity;
    private JTextField txtPrice;
    private JTextField txtType;

    private JButton btnSave;
    private JLabel statusLabel;

    private ProductEditModel model;
    private ProductEditViewController controller;
    public void setFields(ProductDTO dto) {
        txtId.setText(dto.getId());
        txtName.setText(dto.getName());
        txtPrice.setText(String.valueOf(dto.getPrice()));
        txtQuantity.setText(String.valueOf(dto.getQuantity()));
        txtType.setText(dto.getType());
    }

    public ProductEditUI() {
        setTitle("Chỉnh sửa sản phẩm");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0; gbc.gridy = 0;
        add(new JLabel("ID:"), gbc);
        gbc.gridx = 1;
        txtId = new JTextField(20);
        txtId.setEditable(false); // ID không được sửa
        add(txtId, gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Tên:"), gbc);
        gbc.gridx = 1;
        txtName = new JTextField(20);
        add(txtName, gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Số lượng:"), gbc);
        gbc.gridx = 1;
        txtQuantity = new JTextField(20);
        add(txtQuantity, gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Giá:"), gbc);
        gbc.gridx = 1;
        txtPrice = new JTextField(20);
        add(txtPrice, gbc);

        gbc.gridx = 0; gbc.gridy++;
        add(new JLabel("Loại:"), gbc);
        gbc.gridx = 1;
        txtType = new JTextField(20);
        add(txtType, gbc);

        gbc.gridx = 0; gbc.gridy++;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;

        btnSave = new JButton("Lưu thay đổi");
        add(btnSave, gbc);

        gbc.gridy++;
        statusLabel = new JLabel(" ");
        add(statusLabel, gbc);

        btnSave.addActionListener(e -> {
            if (controller != null) {
                try {
                    // Lấy dữ liệu từ các trường nhập
                    String id = txtId.getText();
                    String name = txtName.getText();
                    int quantity = Integer.parseInt(txtQuantity.getText());
                    double price = Double.parseDouble(txtPrice.getText());
                    String type = txtType.getText();

                    controller.saveChanges(id, name, quantity, price, type);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Số lượng và giá phải là số hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Controller chưa được khởi tạo!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public ProductEditUI(ProductEditUseCase useCase, ProductEditModel model, ProductDTO dto) {
        this(); // gọi constructor mặc định

        this.setModel(model);

        ProductEditViewController controller = new ProductEditViewController(useCase, model, dto);
        this.setController(controller);

        // Hiển thị dữ liệu dto lên form
        if (dto != null) {
            txtId.setText(dto.getId());
            txtName.setText(dto.getName());
            txtQuantity.setText(String.valueOf(dto.getQuantity()));
            txtPrice.setText(String.valueOf(dto.getPrice()));
            txtType.setText(dto.getType());
        }
    }

    public void setModel(ProductEditModel model) {
        this.model = model;
        this.model.subscribe(this);
    }

    public void setController(ProductEditViewController controller) {
        this.controller = controller;
    }

    public void display() {
        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void update() {
        if (model != null) {
            statusLabel.setText(model.getMessage());
        }
    }
}
