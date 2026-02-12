package checker;

import railcar.RailCar;

public class Checker {
    public void check(RailCar railCar) {
        System.out.println("Перевірка вагона №: " + railCar.getNumber());
        System.out.println("Опис: " + railCar.getDescription());
        System.out.println("-----------------------------");
    }
}