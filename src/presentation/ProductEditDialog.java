package presentation;

import persistence.ProductDTO;

import javax.swing.*;
import java.awt.*;

public class ProductEditDialog extends JDialog {
    private JTextField nameField, priceField, quantityField, typeField;
    private JButton saveButton;

    private final ProductEditViewController controller;
    private final ProductDTO product;

    public ProductEditDialog(JFrame parent, ProductDTO product, ProductEditViewController controller) {
        super(parent, "Sửa thông tin sản phẩm", true);
        this.controller = controller;
        this.product = product;

        setLayout(new GridLayout(5, 2, 5, 5));

        add(new JLabel("Tên:"));
        nameField = new JTextField(product.getName());
        add(nameField);

        add(new JLabel("Giá:"));
        priceField = new JTextField(String.valueOf(product.getPrice()));
        add(priceField);

        add(new JLabel("Số lượng:"));
        quantityField = new JTextField(String.valueOf(product.getQuantity()));
        add(quantityField);

        add(new JLabel("Loại:"));
        typeField = new JTextField(product.getType());
        add(typeField);

        saveButton = new JButton("Lưu");
        add(saveButton);
        add(new JLabel()); // Spacer

        saveButton.addActionListener(e -> {
            controller.handleSaveClick(
                nameField.getText(),
                priceField.getText(),
                quantityField.getText(),
                typeField.getText(),
                this,
                product
            );
        });

        setSize(300, 250);
        setLocationRelativeTo(parent);
    }
}
