import java.sql.Timestamp;

public class Operation {
    private int idOperation;
    private String cashierFio;
    private String regNumber;
    private String clientFio;
    private String opType;
    private double amount;
    private Timestamp opDatetime;

    public Operation(int idOperation, String cashierFio, String regNumber, String clientFio, String opType, double amount, Timestamp opDatetime) {
        this.idOperation = idOperation;
        this.cashierFio = cashierFio;
        this.regNumber = regNumber;
        this.clientFio = clientFio;
        this.opType = opType;
        this.amount = amount;
        this.opDatetime = opDatetime;
    }

    public int getIdOperation() { return idOperation; }
    public String getCashierFio() { return cashierFio; }
    public String getRegNumber() { return regNumber; }
    public String getClientFio() { return clientFio; }
    public String getOpType() { return opType; }
    public double getAmount() { return amount; }
    public Timestamp getOpDatetime() { return opDatetime; }
}