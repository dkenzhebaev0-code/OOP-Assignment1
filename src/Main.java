public class Main {
    public static void main(String[] args) {
        RentalCar car1 = new RentalCar("Toyota", "Camry", 2020, 15000, true);
        RentalCar car2 = new RentalCar("Hyundai", "Elantra", 2022, 12000);

        System.out.println("До аренды:");
        System.out.println(car1);
        System.out.println(car2);

        System.out.println("Аренда car1 (1-й раз): " + car1.rent());
        System.out.println("Аренда car1 (2-й раз): " + car1.rent());
        System.out.println("Цена за 3 дня car1: " + car1.calculateRentalCost(3));

        car1.returnCar();
        System.out.println("После возврата car1: " + car1);

        car2.setPrice(13500);
        System.out.println("Новая цена car2: " + car2.getPrice());

        try {
            new RentalCar("", "M5", 2024, 20000);
        } catch (IllegalArgumentException e) {
            System.out.println("Отловили ошибку: " + e.getMessage());
        }
    }
}