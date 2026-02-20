package hash;
import java.util.HashSet;

public class intersection {
    public static int Intersection(int [] arr, int []arr2){
     HashSet<Integer> set=new HashSet<>();
        int count=0;
        for(int i=0;i<arr.length;i++){
            set.add(arr[i]);
        }
        for(int i=0;i<arr2.length;i++){
            if(set.contains(arr2[i])){
                count++;
                // System.out.println(arr2[i]); // to print element
                set.remove(arr[i]);
            }
        }
        return count;
    }
     public static void main(String[] args) {
        int []arr1={1,2,3};
        int []arr2={3,4,5};
        System.out.println(Intersection(arr1,arr2));
    
}
}
