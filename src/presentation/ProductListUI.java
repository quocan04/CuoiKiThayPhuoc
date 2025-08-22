package presentation;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * ProductListUI là thành phần hiển thị bảng danh sách sản phẩm.
 * Trách nhiệm duy nhất: nhận dữ liệu và hiển thị.
 */
public class ProductListUI extends JPanel {
    private final JTable table;
    private final DefaultTableModel tableModel;

    public ProductListUI() {
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel();
        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }

    /**
     * Cập nhật dữ liệu bảng (đổ dữ liệu).
     * @param data    Mảng 2 chiều dữ liệu.
     * @param columns Tên cột.
     */
    public void setTableData(Object[][] data, String[] columns) {
        tableModel.setDataVector(data, columns);
    }

    /**
     * Lấy mã sản phẩm của hàng đang chọn.
     * @return Mã hàng hoặc null nếu chưa chọn.
     */
    public String getSelectedProductId() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            return table.getValueAt(selectedRow, 0).toString();
        }
        return null;
    }
    public String getSelectedRowId() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            return table.getValueAt(row, 0).toString(); 
        }
        return null;
    }

    /**
     * Trả về bảng để Controller hoặc FormMain dùng khi cần.
     */
    public JTable getTable() {
        return table;
    }
}
