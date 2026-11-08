
abstract class  Vehicle1{
    String brand;
    int speed;

    Vehicle1(String b, int s){
        this.brand=b;
        this.speed=s;
    }
    abstract void start();
}
class Car1 extends Vehicle1 {
    Car1(String b, int s) {
        super(b,s);
    }

    @Override
    void start() {
        System.out.println("Car engine started");
    }
}
class Bike1 extends Vehicle1{
    Bike1(String b,int s){
        super(b,s);
    }

    @Override
    void start() {
        System.out.println("bike engine started");
    }
    }
    public class polymorshismd10 {

        public static void main(String[] args) {
            Vehicle1[]vehicles={
                    new Car1("BMW",180),
                    new Bike1("KTM",170)
            };
            for(Vehicle1 v:vehicles){
                v.start();
                System.out.println(v.brand);
                System.out.println(v.speed);
            }
//polymorphsim is mean one method can call every different objects .



        }
    }