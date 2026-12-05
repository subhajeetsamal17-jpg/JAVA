interface Servicing {
    int getServiceTime();
}
class Car implements Servicing {

    public int getServiceTime() {
        return 3;
    }
}
class Bike implements Servicing {

    public int getServiceTime() {
        return 2;
    }
}
public class ServiceMain {
    public static void main(String[] args) {

        Servicing car = new Car();
        Servicing bike = new Bike();

        System.out.println(
            "Car service time: " + car.getServiceTime() + " hours"
        );

        System.out.println(
            "Bike service time: " + bike.getServiceTime() + " hours"
        );
    }
}