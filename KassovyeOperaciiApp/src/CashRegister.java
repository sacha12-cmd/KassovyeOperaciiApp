public class CashRegister {
    private int idRegister;
    private String regNumber;
    private String model;
    private double balance;

    public CashRegister(int idRegister, String regNumber, String model, double balance) {
        this.idRegister = idRegister;
        this.regNumber = regNumber;
        this.model = model;
        this.balance = balance;
    }

    public int getIdRegister() { return idRegister; }
    public String getRegNumber() { return regNumber; }
    public String getModel() { return model; }
    public double getBalance() { return balance; }
}