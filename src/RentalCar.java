public class RentalCar{

    private static int nextId = 1;
    private final int id;
    private String brand;
    private String model;
    private int year;
    private double price;
    private boolean available;

    public RentalCar( String brand, String model, int year, double price, boolean available) {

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

        this.id = nextId++;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.available = available;
    }
        public RentalCar(String brand, String model, int year, double price){
            this(brand, model, year, price, true);
        }
    // геттеры толкько читакм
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
    //айди ушин сет керек емес, ойткены ол файнал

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
        available = false;
        return true;
    }

    public void returnCar(){
        available = true;
    }

    public double calculateRentalCost(int days){
        if( days <= 0 ){
            throw new IllegalArgumentException("Days must be positive");
        }
        return price * days;
    }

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