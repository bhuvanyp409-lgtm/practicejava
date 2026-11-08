abstract class Animal {
    abstract void sound();
}class Dog extends Animal{
    @Override
    void sound() {
        System.out.println("bark");
    }
}
public class animald10{
    public static void main(String[] args){
        Animal a=new Dog();
        a.sound();
        a.sound();
    }
}

