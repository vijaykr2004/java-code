public class power {
    public static int calpower(int x,int n){
       if(x==0)
       return 0;
       if(n==0)
        return 1;
      int calpower_n1=calpower(x,n-1);
      return x*calpower_n1;
        
    }
    public static void main(String[] args) {
    int x=2;
    int n=5;
    int ans= calpower(x,n);
    System.out.println(ans);
    }
}
