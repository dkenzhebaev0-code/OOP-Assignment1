void main() {
    RentalAgency agency = new RentalAgency(10);

    RentalCar car1 = new RentalCar("Toyota", "Camry", 2020, 15000);
    RentalCar car2 = new RentalCar("Hyundai", "Elantra", 2022, 12000);
    RentalCar car3 = new RentalCar("BMW", "M5", 2024, 20000);
    RentalCar car4 = new RentalCar("Mers", "w211", 2001, 10000, false);

    IO.println("Добавили car1: " + agency.add(car1));
    IO.println("Добавили car2: " + agency.add(car2));
    IO.println("Добавили car3: " + agency.add(car3));
    IO.println("Добавили car4: " + agency.add(car4));

    IO.println("\nВсе машины:");
    IO.println(car1);
    IO.println(car2);
    IO.println(car3);
    IO.println(car4);

    IO.println("\nПоиск по ID: " + agency.searchById(car1.getId()));
    IO.println("Средняя цена: " + agency.averagePrice());

    IO.println("Первая аренда: " + car1.rent()); //тойотаны арендага аламыз(true)
    IO.println("Повторная аренда: " + car1.rent()); //екыншы рет алгымыз келсе(false)
    IO.println("Цена за 3 дня: " + car1.calculateRentalCost(3));

    IO.println("Доступных машин: "
            + agency.getAvailableCars().length);

    car1.returnCar();
    IO.println("Доступных после возврата: "
            + agency.getAvailableCars().length);

    IO.println("Удалили car2: " + agency.removeById(car2.getId()));
    IO.println("Поиск удалённой машины: "
            + agency.searchById(car2.getId()));

    try {
        new RentalCar("", "M5", 2024, 20000);
    } catch (IllegalArgumentException e) {
        IO.println("Ошибка: " + e.getMessage());
    }
}
