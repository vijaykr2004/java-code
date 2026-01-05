public class checksirted {
    public static boolean check(int[]a,int idx){
    if(idx==a.length-1){
        return true;
    }
    if(a[idx]<a[idx+1])
    return check(a, idx+1);
    else
    return false;


    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,4,5};
        boolean res=check(arr,0);
        System.out.println(res);
    }
}
