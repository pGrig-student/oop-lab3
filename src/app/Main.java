package app;

import checker.Checker;
import railcar.AnimalCar;
import railcar.PassengerCar;
import railcar.PostCar;
import railcar.RailCar;

public class Main {
    public static void main(String[] args) {
        RailCar[] train = {
                new PostCar("P-001"),
                new PassengerCar("PASS-777", 54),
                new AnimalCar("A-99")
        };

        Checker checker = new Checker();

        System.out.println("=== РОБОТА ПЕРЕВІРЯЮЧОГО ===");
        for (RailCar car : train) {
            checker.check(car);
        }

        System.out.println("=== ДЕТАЛІ ВАНТАЖУ ===");
        for (RailCar car : train) {
            System.out.println("Вагон " + car.getNumber() + ":");
            System.out.println(" - Тип вантажу: " + car.cargo());
            System.out.println(" - Кількість/Об'єм: " + car.volume());
            System.out.println();
        }
    }
}