public class RentalCarTest {
    public static void main(String[] args){
        RentalCar car = new RentalCar("Toyota", "Camry", 2020, 15000);

        check("Цена машины", car.getPrice() == 15000);

        check("Машина доступна", car.isAvailable());

        check("Первая аренда", car.rent());
        check("Повторная аренда", !car.rent());
        check("Машина занята", !car.isAvailable());

        car.returnCar();
        check("После возврата доступна", car.isAvailable());

        check("Цена за 3 дня", car.calculateRentalCost(3) == 45000);
        check("Цена за 1 день", car.calculateRentalCost(1) == 15000);

        try {
            new RentalCar("", "Camry", 2020, 15000);
            check("Пустой бренд", false);
        } catch (IllegalArgumentException e) {
            check("Пустой бренд", true);
        }

        try {
            new RentalCar("Toyota", "Camry", 2020, 0);
            check("Нулевая цена", false);
        } catch (IllegalArgumentException e) {
            check("Нулевая цена", true);
        }

        try {
            car.calculateRentalCost(0);
            check("Ноль дней аренды", false);
        } catch (IllegalArgumentException e) {
            check("Ноль дней аренды", true);
        }

        try {
            car.setYear(1800);
            check("Недопустимый год", false);
        } catch (IllegalArgumentException e) {
            check("Недопустимый год", true);
        }

    }
    public static void check(String name, boolean condition){
        System.out.println((condition ? "PASS: " : "FAIL: ")+ name);
    }
}
