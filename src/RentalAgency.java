public class RentalAgency {

    private RentalCar[] cars;
    private int count;

    public RentalAgency(int capacity) {
        cars = new RentalCar[capacity];
        count = 0;


        }
    public boolean add(RentalCar car){
        if ( car == null || count == cars.length){
            return false;
        }
        cars[count] = car;
        count++;
        return true;
    }
    public RentalCar searchById(int id) {
        for (int i = 0; i < count; i++) {
            if (cars[i].getId() == id) {
                return cars[i];
            }
        }
        return null;
    }
    public double averagePrice(){
        if ( count == 0 ) {
            return 0;
        }
        double sum = 0;

        for (int i = 0; i < count; i++) {
            sum += cars[i].getPrice();
        }
        return sum / count;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (cars[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    cars[j] = cars[j + 1];
                }

                count--;
                cars[count] = null;
                return true;
            }
        }
        return false;
    }

    public RentalCar[] getAvailableCars() {
        int availableCount = 0;

        for (int i = 0; i < count; i++) {
            if (cars[i].isAvailable()) {
                availableCount++;
            }
        }

        RentalCar[] result = new RentalCar[availableCount];
        int index = 0;

        for (int i = 0; i < count; i++) {
            if (cars[i].isAvailable()) {
                result[index] = cars[i];
                index++;
            }
        }

        return result;
    }
}