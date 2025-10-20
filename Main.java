public class Main {

    public static void main(String[] args) {

    }

    public static Car[] getCarByBrend(Car[] cars, String brand) {

       int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equals(brand)) {
                count++;
            }
        }

        Car[] result = new Car[count];
        int index = 0;
        for (Car car : cars) {
            if (car.getBrand().equals(brand)) {
                result[index++] = car;
            }
        }
        return result;
    }

    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brand, int years) {
    
        int currentYear = java.time.Year.now().getValue();
        int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equals(brand) && (currentYear - car.getYear()) > years) {
                count++;
            }
        }

        Car[] result = new Car[count];
        int index = 0;
        for (Car car : cars) {
            if (car.getBrand().equals(brand) && (currentYear - car.getYear()) > years) {
                result[index++] = car;
            }
        }
        return result;
    }
} 