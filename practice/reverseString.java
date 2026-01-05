public class reverseString {
    public static void Reversestr(String s,int index){
    if(index==0){
        System.out.println(s.charAt(index));
        return;
    }
    System.out.println(s.charAt(index));
    Reversestr(s,index-1);
    }
    public static void main(String[] args) {
        String str="adcbefg";
        int index=str.length()-1;
        Reversestr(str,index);




    }
    
}
