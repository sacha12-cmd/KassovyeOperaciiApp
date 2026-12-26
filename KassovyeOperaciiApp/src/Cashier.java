public class Cashier {
    private int idCashier;
    private String lastName;
    private String firstName;
    private String middleName;
    private int shiftNumber;
    private String phone;

    public Cashier(int idCashier, String lastName, String firstName, String middleName, int shiftNumber, String phone) {
        this.idCashier = idCashier;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.shiftNumber = shiftNumber;
        this.phone = phone;
    }

    public int getIdCashier() { return idCashier; }
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    public int getShiftNumber() { return shiftNumber; }
    public String getPhone() { return phone; }
}
