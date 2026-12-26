import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CashierDAO {
    public List<Cashier> getAllCashiers() {
        List<Cashier> list = new ArrayList<>();
        String sql = "SELECT * FROM cashiers";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Cashier(
                    rs.getInt("id_cashier"),
                    rs.getString("last_name"),
                    rs.getString("first_name"),
                    rs.getString("middle_name"),
                    rs.getInt("shift_number"),
                    rs.getString("phone")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
