public class RentalCar{

    //variables
    private static int nextId = 1;
    private final int id;
    private String brand;
    private String model;
    private int year;
    private double price;
    private boolean available;

    //конструктор чтобы создать машину через new
    public RentalCar( String brand, String model, int year, double price, boolean available) {

        //default checks
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand must not be blank");
        }
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model must not be blank");
        }
        if (year < 1886 || year > 2027) {
            throw new IllegalArgumentException("Invalid year: " + year);
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        //save data in constr
        this.id = nextId++;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.available = available;
    }
    // second constr, without available
        public RentalCar(String brand, String model, int year, double price){
            this(brand, model, year, price, true);
        }
    // геттеры толкько читаем
    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    // сеттеры меняем с проверкой

    // айди ушин сет керек емес, ойткены ол файнал

    public void setBrand(String brand) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Brand must not be blank");
        }
        this.brand = brand;
    }

    public void setModel(String model) {
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model must not be blank");
        }
        this.model = model;
    }

    public void setYear(int year) {
        if (year < 1886 || year > 2027) {
            throw new IllegalArgumentException("Invalid year: " + year);
        }
        this.year = year;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.price = price;
    }
    public boolean rent(){
        if (!available){
            return false;
        }
        available = false;   // если свободна, делаем ее занятой и возврощаем тру
        return true;
    }

    public void returnCar(){
        available = true;
    }
    //проверка колво дней и расчет стоимости
    public double calculateRentalCost(int days){
        if( days <= 0 ){
            throw new IllegalArgumentException("Days must be positive");
        }
        return price * days;
    }
    //собираем данные машины в текст
    @Override
    public String toString(){
        return "RentalCar{id=" + id +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", price=" + price +
                ", available=" + available +
                '}';
    }
}