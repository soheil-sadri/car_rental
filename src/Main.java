public class Main {
    public static void main(String[] args) {

        CarDAO carDAO = new CarDAO();

        Car car = new Car("BMW", "X5", 2023, 120.0, true);
        carDAO.addCar(car);

        System.out.println("📋 List of Cars:");

        for (Car c : carDAO.getAllCars()) {
            System.out.println(c);
        }
    }
}