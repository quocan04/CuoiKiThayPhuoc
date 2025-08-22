package persistence;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO implements ProductDAOGateway {

    private Connection conn;

    public ProductDAO() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String username = "root";
        String password = "123456";
        String url = "jdbc:mysql://127.0.0.1:3306/productdb?useSSL=false&serverTimezone=UTC";
        conn = DriverManager.getConnection(url, username, password);
        System.out.println("Connected to productdb!");
    }

    @Override
    public List<ProductDTO> getAll() {
        List<ProductDTO> list = new ArrayList<>();
        String sql = "SELECT id, name, quantity, price, manufacturer, receiveDate, supplier, " +
                     "mfgDate, expDate, warrantyMonths, power, type FROM product";

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                ProductDTO dto = new ProductDTO();
                dto.setId(rs.getString("id"));
                dto.setName(rs.getString("name"));
                dto.setQuantity(rs.getInt("quantity"));
                dto.setPrice(rs.getDouble("price"));
                dto.setManufacturer(rs.getString("manufacturer"));
                dto.setReceiveDate(rs.getDate("receiveDate"));
                dto.setSupplier(rs.getString("supplier"));
                dto.setMfgDate(rs.getDate("mfgDate"));
                dto.setExpDate(rs.getString("expDate"));
                dto.setWarrantyMonths(rs.getInt("warrantyMonths"));
                dto.setPower(rs.getString("power"));
                dto.setType(rs.getString("type"));
                list.add(dto);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public ProductDTO getById(String id) {
        ProductDTO dto = null;
        String sql = "SELECT id, name, quantity, price, manufacturer, receiveDate, supplier, " +
                     "mfgDate, expDate, warrantyMonths, power, type FROM product WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    dto = new ProductDTO();
                    dto.setId(rs.getString("id"));
                    dto.setName(rs.getString("name"));
                    dto.setQuantity(rs.getInt("quantity"));
                    dto.setPrice(rs.getDouble("price"));
                    dto.setManufacturer(rs.getString("manufacturer"));
                    dto.setReceiveDate(rs.getDate("receiveDate"));
                    dto.setSupplier(rs.getString("supplier"));
                    dto.setMfgDate(rs.getDate("mfgDate"));
                    dto.setExpDate(rs.getString("expDate"));
                    dto.setWarrantyMonths(rs.getInt("warrantyMonths"));
                    dto.setPower(rs.getString("power"));
                    dto.setType(rs.getString("type"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dto;
    }

    @Override
    public void update(ProductDTO dto) {
        String sql = "UPDATE product SET name = ?, price = ?, quantity = ?, type = ?, " +
                     "manufacturer = ?, receiveDate = ?, supplier = ?, mfgDate = ?, " +
                     "expDate = ?, warrantyMonths = ?, power = ? WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, dto.getName());
            stmt.setDouble(2, dto.getPrice());
            stmt.setInt(3, dto.getQuantity());
            stmt.setString(4, dto.getType());
            stmt.setString(5, dto.getManufacturer());
            stmt.setDate(6, dto.getReceiveDate() != null ? new java.sql.Date(dto.getReceiveDate().getTime()) : null);
            stmt.setString(7, dto.getSupplier());
            stmt.setDate(8, dto.getMfgDate() != null ? new java.sql.Date(dto.getMfgDate().getTime()) : null);
            stmt.setString(9, dto.getExpDate());
            stmt.setInt(10, dto.getWarrantyMonths());
            stmt.setString(11, dto.getPower());
            stmt.setString(12, dto.getId());

            int rows = stmt.executeUpdate();
            System.out.println("Cập nhật " + rows + " dòng.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

//    @Override
//    public boolean editProduct(String id) {
//        // Ví dụ: tăng số lượng sản phẩm lên 1
//        ProductDTO product = getById(id);
//        if (product == null) return false;
//
//        product.quantity += 1;
//        update(product);
//        return true;
//    }

	@Override
	public void insert(ProductDTO dto) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void delete(String id) {
		// TODO Auto-generated method stub
		
	}
}
