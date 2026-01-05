class mathoperation {
    int add (int a ,  int  b){
        return a +b ;
    }
    int add (int a ,  int  b,int c){
        return a +b+c ;
    }
    double add (double a ,  double  b){
        return a +b ;
    }
    
    
}
class vehical {
    void drive (){
        System.out.println("this is a vehical class ");
    }
}
class car extends vehical{
    @Override
    void drive(){
        System.out.println("this is a car");
    }
}
    class bike extends vehical{
    @Override
    void drive(){
        System.out.println("this is a bike");
    }
}
class Animal{
    public Animal(String type){
        System.out.println("Animal class with Type "+ type);
    }
}
class Dog extends Animal{
    Dog(){
    super("Dog");
    
}
}
public class polymorphism{
    public static void main(String[] args) {
    // vehical v0=new vehical();
    // vehical v1 =new car();
    // vehical v2 = new bike();
    // v0.drive();
    // v1.drive();
    // v2.drive();
    // Animal a3 = new Dog();  

    }
}
 