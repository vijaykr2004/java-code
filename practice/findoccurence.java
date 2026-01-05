public class findoccurence {
    public static int first=-1;
    public static int last=-1;
    public static void findoccur(String s,int index,char ele){
        if(index==s.length()){
            System.out.println(first);
            System.out.println(last);
            return;
        }
        char currchar=s.charAt(index);
        if(currchar==ele){
            if (first==-1) 
                first=index;
            else
                last=index;
            
        }
        findoccur(s, index+1, ele);
    }
    public static void main(String[] args) {
        String str="wnjdhwjdwhfajdwjguiqjkekqdjqbxsbjdqgqdq";
        findoccur(str, 0, 'w');
    }
    
}
