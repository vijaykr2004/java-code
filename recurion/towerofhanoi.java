public class towerofhanoi {
    public static void disctransfer(int n,String s,String h,String d ){
        if(n==1){
        System.out.println("disk transfer "+n+ " from " +s+ "to " +d);
        return;
}
        
        disctransfer(n-1,s,d,h);
        System.out.println("disk transfer " +n+ " from "  +s+ "to  " +d);
        
        disctransfer(n-1, h, s, d);
        

    }
    public static void main(String[] args) {
        int noofdisc=3;
        disctransfer(noofdisc,"source","helper ","destination");
    }
    
}
