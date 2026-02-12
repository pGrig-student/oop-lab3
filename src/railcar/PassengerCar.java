package railcar;

public class PassengerCar extends RailCar {
    private int seats;

    public PassengerCar(String number, int seats) {
        super(number);
        this.seats = seats;
    }

    @Override
    public String cargo() { return "люди (пасажири)"; }

    @Override
    public int volume() { return seats; }

    @Override
    public String getDescription() {
        return "Комфортабельний пасажирський вагон на " + seats + " місць.";
    }
}