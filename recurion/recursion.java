public class recursion {
public static int sumofnatural(int n){
    if(n==1) return 1;
    return n + sumofnatural(n-1);
}
public static void main(String[] args) {
    int n=5;
    System.out.println(sumofnatural(n));
}
}

