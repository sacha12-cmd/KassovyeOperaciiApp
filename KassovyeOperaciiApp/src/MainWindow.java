import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainWindow extends JFrame {
    private DefaultTableModel cashiersModel, registersModel, clientsModel, operationsModel;

    public MainWindow() {
        Database.testConnection();
        setTitle("Автоматизированная система учета кассовых операций");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(940, 560);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        cashiersModel = new DefaultTableModel(new String[]{"ID", "Фамилия", "Имя", "Отчество", "Смена", "Телефон"}, 0);
        tabbedPane.addTab("Кассиры", createTabPanel("Справочник кассиров", cashiersModel));

        registersModel = new DefaultTableModel(new String[]{"ID", "Номер кассы", "Модель", "Остаток (руб.)"}, 0);
        tabbedPane.addTab("Кассы", createTabPanel("Контрольно-кассовые аппараты", registersModel));

        clientsModel = new DefaultTableModel(new String[]{"ID", "Фамилия", "Имя", "Отчество", "Паспорт", "Телефон"}, 0);
        tabbedPane.addTab("Клиенты", createTabPanel("Реестр клиентов", clientsModel));

        operationsModel = new DefaultTableModel(new String[]{"ID операции", "Кассир", "Касса", "Клиент", "Вид операции", "Сумма (руб.)", "Дата и время"}, 0);
        tabbedPane.addTab("Операции", createTabPanel("Журнал кассовых операций", operationsModel));

        add(tabbedPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        JButton btnRefresh = new JButton("Обновить данные");
        JButton btnExit = new JButton("Выход");
        btnRefresh.addActionListener(e -> loadAllData());
        btnExit.addActionListener(e -> System.exit(0));
        bottomPanel.add(btnRefresh);
        bottomPanel.add(btnExit);
        add(bottomPanel, BorderLayout.SOUTH);

        loadAllData();
    }

    private JPanel createTabPanel(String headerText, DefaultTableModel model) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel header = new JLabel(headerText, SwingConstants.CENTER);
        header.setFont(new Font("Tahoma", Font.BOLD, 14));
        panel.add(header, BorderLayout.NORTH);
        panel.add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        return panel;
    }

    private void loadAllData() {
        cashiersModel.setRowCount(0);
        for (Cashier c : new CashierDAO().getAllCashiers()) {
            cashiersModel.addRow(new Object[]{c.getIdCashier(), c.getLastName(), c.getFirstName(), c.getMiddleName(), c.getShiftNumber(), c.getPhone()});
        }

        registersModel.setRowCount(0);
        for (CashRegister r : new CashRegisterDAO().getAllRegisters()) {
            registersModel.addRow(new Object[]{r.getIdRegister(), r.getRegNumber(), r.getModel(), r.getBalance()});
        }

        clientsModel.setRowCount(0);
        for (Client cl : new ClientDAO().getAllClients()) {
            clientsModel.addRow(new Object[]{cl.getIdClient(), cl.getLastName(), cl.getFirstName(), cl.getMiddleName(), cl.getPassportSeriesNum(), cl.getPhone()});
        }

        operationsModel.setRowCount(0);
        for (Operation op : new OperationDAO().getAllOperations()) {
            operationsModel.addRow(new Object[]{op.getIdOperation(), op.getCashierFio(), op.getRegNumber(), op.getClientFio(), op.getOpType(), op.getAmount(), op.getOpDatetime()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}