package railcar;

public class PostCar extends RailCar {
    public PostCar(String number) {
        super(number);
    }

    @Override
    public String cargo() { return "поштовий вантаж (посилки, листи)"; }

    @Override
    public int volume() { return 50; }

    @Override
    public String getDescription() {
        return "Вагон для перевезення пошти. Обладнаний стелажами для сортування.\n ";
    }
}
