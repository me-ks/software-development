public class Abonent {
    private String lastName;
    private String address;
    private int internalTime;
    private int internationalTime;

    public Abonent(String lastName, String address, int internalTime, int internationalTime) {
        if (internalTime < 0 || internationalTime < 0) {
            throw new IllegalArgumentException("Час розмов не може бути від'ємним!");
        }
        this.lastName = lastName;
        this.address = address;
        this.internalTime = internalTime;
        this.internationalTime = internationalTime;
    }

    public String getLastName() { return lastName; }
    public String getAddress() { return address; }
    public int getInternalTime() { return internalTime; }
    public int getInternationalTime() { return internationalTime; }
}