package garciapaul1.Screens;

import java.sql.*;
import java.util.ArrayList;
import Database.DBConnection;


public class ProductDAO {

    public static boolean insertProduct(
            String barcode,
            String productName,
            int categoryId,
            String description,
            double costPrice,
            double unitPrice,
            int stockQty,
            int reorderLevel,
            Integer supplierId,      // nullable
            String unitOfMeasure,
            String status
    ) {
        String sql = """
    INSERT INTO products
    (barcode, product_name, category_id, description, cost_price, unit_price,
     stock_quantity, reorder_level, supplier_id, unit_of_measure, status)
    VALUES (NULL, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
""";

try (Connection con = DBConnection.getConnection();
     PreparedStatement ps = con.prepareStatement(sql)) {

    ps.setString(1, productName);
    ps.setInt(2, categoryId);
    ps.setString(3, description);
    ps.setDouble(4, costPrice);
    ps.setDouble(5, unitPrice);
    ps.setInt(6, stockQty);
    ps.setInt(7, reorderLevel);

    if (supplierId == null) ps.setNull(8, java.sql.Types.INTEGER);
    else ps.setInt(8, supplierId);

    ps.setString(9, unitOfMeasure);
    ps.setString(10, status);

    return ps.executeUpdate() == 1;

        } catch (SQLIntegrityConstraintViolationException dup) {
            // barcode unique, etc.
            javax.swing.JOptionPane.showMessageDialog(null,
                    "Duplicate value found (barcode might already exist).");
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(null, "DB Error: " + e.getMessage());
            return false;
        }
    }

    public static ArrayList<Object[]> fetchProductsForTable() {
        String sql = """
            SELECT p.barcode, p.product_id, p.product_name,
                   c.category_name,
                   p.description,
                   p.cost_price, p.unit_price,
                   p.stock_quantity, p.reorder_level,
                   COALESCE(s.supplier_name,'') AS supplier_name,
                   p.unit_of_measure, p.status
            FROM products p
            JOIN categories c ON c.category_id = p.category_id
            LEFT JOIN suppliers s ON s.supplier_id = p.supplier_id
            ORDER BY p.product_id DESC
        """;

        ArrayList<Object[]> rows = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                rows.add(new Object[]{
                        rs.getString("barcode"),
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("category_name"),
                        rs.getString("description"),
                        rs.getDouble("cost_price"),
                        rs.getDouble("unit_price"),
                        rs.getInt("stock_quantity"),
                        rs.getInt("reorder_level"),
                        rs.getString("supplier_name"),
                        rs.getString("unit_of_measure"),
                        rs.getString("status")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(null, "DB Error: " + e.getMessage());
        }

        return rows;
    }
}
