package hash;
import java.util.HashSet;
public class hastset {
    public static void main(String[] args) {
        HashSet<Integer> set=new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        if(set.contains(1))
            System.out.println("contains");
        if(!set.contains(6))
            System.out.println("not contain");
        
    }

    
}
