public class permutation {
    public static void perm(String str, String combination){
    if(str.length()==0){
        System.out.println(combination);
        return;
    }
    for(int i=0;i<str.length();i++){
        char curr= str.charAt(i);
        String newstr=str.substring(0,i)+str.substring(i+1);
        perm(newstr, combination+curr);
    }

    }
    public static void main(String[] args) {
    String str="abc";
    perm(str,"");
    }
    
}
