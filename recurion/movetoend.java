public class movetoend {
    public static void move(String str,int idx,int count,String str1){
    if(idx==str.length()){
    for(int i=0;i<count;i++){
    str1+='x';
    }
    System.out.println(str1);
    return;
    }
    char curr= str.charAt(idx);
    if(curr=='x'){
    count++;
    move(str, idx+1, count, str1);
    }
    else{
    str1+=curr;
    move(str, idx+1, count,str1);
    
    }



    }
    public static void main(String[] args) {
    String str="agjhjdgxjjhxjjhjhxjjx";
    move(str, 0, 0,"");
        
    }
    
    
}
