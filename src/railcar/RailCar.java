package railcar;

public abstract class RailCar {
    protected String number;

    public RailCar(String number) {
        this.number = number;
    }

    public abstract String cargo();

    public abstract int volume();

    public abstract String getDescription();
    public String getNumber() {
        return number;
    }
}
