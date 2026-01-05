public class substring {
    public static void subsequence(String str,int idx,String newstr){
    if(idx==str.length()){
    System.out.println(newstr);
    return;
    }
    char curr=str.charAt(idx);
    subsequence(str, idx+1, newstr+curr);

    subsequence(str, idx+1, newstr);


    }
    public static void main(String[] args) {
        
    String str="abc" ;
    subsequence(str,0,"");
    }
}
