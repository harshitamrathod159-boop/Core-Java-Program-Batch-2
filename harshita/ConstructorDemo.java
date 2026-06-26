package 
public class ConstructorDemo {
    ConstructorDemo(){
        System.out.println("Hello I'm Constructor");
    }
    ConstructorDemo(String name){
        System.out.println("Hello I'm Constructor 2"+name);
    }
    ConstructorDemo(int a){
        System.out.println(a);
    }
    public static void main(String[] args) {
        ConstructorDemo obj1 = new ConstructorDemo();
        ConstructorDemo obj2 = new ConstructorDemo("Akash");
        ConstructorDemo obj3 = new ConstructorDemo(33);
    }
    
}
