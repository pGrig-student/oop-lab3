package railcar;

public class AnimalCar extends RailCar {
    public AnimalCar(String number) {
        super(number);
    }

    @Override
    public String cargo() { return "тварини (худоба, коні)"; }

    @Override
    public int volume() { return 12; }

    @Override
    public String getDescription() {
        return "Спеціалізований вагон із системами вентиляції та напування.";
    }
}