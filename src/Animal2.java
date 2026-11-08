abstract class  Vehicle{
    String brand;
    int speed;

    Vehicle(String b, int s){
        this.brand=b;
        this.speed=s;
    }
    abstract void start();
}
class Car extends Vehicle {
    Car(String b, int s) {
    super(b,s);
}

    @Override
    void start() {
        System.out.println("Car engine started");
    }
}
class Bike extends Vehicle{
    Bike(String b,int s){
        super(b,s);
    }

    @Override
    void start() {
        System.out.println("bike engine started");
    }
}
public class Animal2 {
    public static void main(String[] args){
        Car C=new Car("BMW",200);
        Bike b=new Bike("KTM",170);
        System.out.println(C.brand);
        System.out.println(C.speed);
        C.start();
        System.out.println(b.brand);
        System.out.println(b.speed);
        b.start();
    }
}
