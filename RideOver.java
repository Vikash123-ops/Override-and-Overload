class Parent{
    void sayHello(){
        System.out.println("I am parent class");

    }
}
class Child extends Parent{
    void sayhello(){
        System.out.println("I am child class");

    }

}
public class RideOver{
    public static void main(String[] args) {
        Child x=new Child();
        x.sayhello();
    }
}