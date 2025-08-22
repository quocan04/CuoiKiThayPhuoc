
package presentation;

import javax.swing.*;
import java.awt.*;


public class FormMainUI extends JFrame {
    private final JTable table = new JTable();
    private final JButton btnAdd = new JButton("Thêm hàng hóa");
    private final JButton btnEdit = new JButton("Sửa hàng hóa");
    private final JButton btnDelete = new JButton("Xóa hàng hóa");
    private final JButton btnTotal = new JButton("Tổng số lượng");
    private final JButton btnExpiring = new JButton("Sắp hết hạn");
    private final JButton btnList = new JButton("In danh sách");
    private final JButton btnAverage = new JButton("Trung bình điện máy");

    public FormMainUI() {
        setTitle("Phần mềm quản lý hàng hóa");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnTotal);
        buttonPanel.add(btnExpiring);
        buttonPanel.add(btnList);
        buttonPanel.add(btnAverage);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public void bind(FormMainController controller) {
        btnAdd.addActionListener(e -> controller.handleAdd());
        btnEdit.addActionListener(e -> controller.handleEdit()); 
//        btnDelete.addActionListener(e -> controller.handleDelete(getSelectedRowId()));
        btnTotal.addActionListener(e -> controller.handleTotalQuantity());
        btnExpiring.addActionListener(e -> controller.handleExpiringSoon());
        btnList.addActionListener(e -> controller.handlePrintList());
        btnAverage.addActionListener(e -> controller.handleAverageForElectronics());
    }



    public JTable getTable() {
        return table;
    }
}
