import java.util.ArrayList;
import java.util.List;

public class list {
    public static void main(String[] args) {
        List<Object> list = new ArrayList<>();
        list.add("Hello");
        list.add("World");
        list.add(1);  
        list.add(2.5);
        list.add(true);
        list.add("Hello");

        System.out.println(list);
        // int num = (Integer) list.get(1);
        // System.out.println("The integer at index 2 is: " + num);
        for (Object item : list) {
        System.out.println(item);
        }
        
    }
}