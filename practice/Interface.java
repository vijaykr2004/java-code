class parent{
void showparent(){
    System.out.println("parent Method");
}
}
class child extends parent{
    void showchild(){
        System.out.println("child Method");
    }
}
class subchild extends child{
    void showsubchild(){
        System.out.println("subchild Method");
    }
}
public class Interface {
    public static void main(String[] args) {
        subchild c1=new subchild();
        c1.showchild();
        c1.showparent();
        c1.showsubchild();
    } 
    
}
