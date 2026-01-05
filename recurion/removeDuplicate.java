public class removeDuplicate {
    public static boolean [] freq=new boolean [26];
    public static void removedup(String str,int idx,String newstr){
        if(idx==str.length()){
            System.out.println(newstr);
            return;
        }
        char curr =str.charAt(idx);
        if(freq[curr-'a']==true)
        removedup(str, idx+1, newstr);
        else{
        newstr+=curr;
        freq[curr-'a']=true;
        removedup(str, idx+1, newstr);
        }


    }
    public static void main(String[] args) {
    String str="abbccaada";
    removedup(str,0,"");
    }

}
