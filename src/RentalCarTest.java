public class RentalCarTest {
    public static void main(String[] args){
        RentalCar car = new RentalCar("Toyota", "Camry", 2020, 15000);
        check("Цена машины", car.getPrice() == 15000);
    }
    public static void check(String name, boolean condition){
        System.out.println((condition ? "PASS: " : "FAIL: ")+ name);
    }
}
