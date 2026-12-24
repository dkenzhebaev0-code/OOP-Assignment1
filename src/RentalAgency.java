public class RentalAgency {

    private final RentalCar[] cars;
    private int count;

    //капасити в мейн
    public RentalAgency(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        cars = new RentalCar[capacity];
        count = 0;


        }
        //this metod aim just add new car in array
    public boolean add(RentalCar car){
        //деф проверка
        if ( car == null || count == cars.length){
            return false;
        }
        cars[count] = car;  //ложим машину в массив
        count++;  // и увеличиваем счетчик
        return true;
    }
    //пойск по айди машины
  public RentalCar searchById(int id) {
        for (int i = 0; i < count; i++) {
            if (cars[i].getId() == id) {
                return cars[i];
            }
        }
        return null;
    }
    //средняя цена машин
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
    //удаление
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
    //вернуть новый массив только со свободными машинами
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