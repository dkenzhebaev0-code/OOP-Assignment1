public class Main {
    public static void main(String[] args) {
        RentalAgency agency = new RentalAgency(3);

        RentalCar car1 = new RentalCar("Toyota", "Camry", 2020, 15000);
        RentalCar car2 = new RentalCar("Hyundai", "Elantra", 2022, 12000);

        System.out.println("Добавили car1: " + agency.add(car1));
        System.out.println("Добавили car2: " + agency.add(car2));

        System.out.println("\nВсе машины:");
        System.out.println(car1);
        System.out.println(car2);

        System.out.println("\nПоиск по ID: " + agency.searchById(car1.getId()));
        System.out.println("Средняя цена: " + agency.averagePrice());

        System.out.println("Первая аренда: " + car1.rent());
        System.out.println("Повторная аренда: " + car1.rent());
        System.out.println("Цена за 3 дня: " + car1.calculateRentalCost(3));

        System.out.println("Доступных машин: "
                + agency.getAvailableCars().length);

        car1.returnCar();
        System.out.println("Доступных после возврата: "
                + agency.getAvailableCars().length);

        System.out.println("Удалили car2: " + agency.removeById(car2.getId()));
        System.out.println("Поиск удалённой машины: "
                + agency.searchById(car2.getId()));

        try {
            new RentalCar("", "M5", 2024, 20000);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
