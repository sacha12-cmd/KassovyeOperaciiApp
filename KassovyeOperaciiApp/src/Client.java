public class Client {
    private int idClient;
    private String lastName;
    private String firstName;
    private String middleName;
    private String passportSeriesNum;
    private String phone;

    public Client(int idClient, String lastName, String firstName, String middleName, String passportSeriesNum, String phone) {
        this.idClient = idClient;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.passportSeriesNum = passportSeriesNum;
        this.phone = phone;
    }

    public int getIdClient() { return idClient; }
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    public String getPassportSeriesNum() { return passportSeriesNum; }
    public String getPhone() { return phone; }
}