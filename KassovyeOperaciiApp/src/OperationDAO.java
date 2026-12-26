import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OperationDAO {
    public List<Operation> getAllOperations() {
        List<Operation> list = new ArrayList<>();
        String sql = "SELECT o.id_operation, CONCAT(c.last_name, ' ', c.first_name) AS cashier_fio, " +
                     "r.reg_number, CONCAT(cl.last_name, ' ', cl.first_name) AS client_fio, " +
                     "o.op_type, o.amount, o.op_datetime " +
                     "FROM operations o " +
                     "LEFT JOIN cashiers c ON o.id_cashier = c.id_cashier " +
                     "LEFT JOIN cash_registers r ON o.id_register = r.id_register " +
                     "LEFT JOIN clients cl ON o.id_client = cl.id_client";
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Operation(
                    rs.getInt("id_operation"),
                    rs.getString("cashier_fio"),
                    rs.getString("reg_number"),
                    rs.getString("client_fio"),
                    rs.getString("op_type"),
                    rs.getDouble("amount"),
                    rs.getTimestamp("op_datetime")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}