import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CashRegisterDAO {
    public List<CashRegister> getAllRegisters() {
        List<CashRegister> list = new ArrayList<>();
        String sql = "SELECT * FROM cash_registers";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new CashRegister(
                    rs.getInt("id_register"),
                    rs.getString("reg_number"),
                    rs.getString("model"),
                    rs.getDouble("balance")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
