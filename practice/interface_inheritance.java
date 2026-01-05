interface A{
    void show();
}
interface B{
    void show();
}
class C implements A,B{
    public void show(){
        System.out.println("multiple inheritance");
    }
}
public class interface_inheritance {
    public static void main(String[] args) {
        C obj = new C();
        obj.show();
    }
}
