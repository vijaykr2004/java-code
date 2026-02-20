package hash;
import java.util.HashMap;

public class Iteratornig {
    public static String getstart(HashMap<String,String> tick){
        HashMap<String,String> revMap=new HashMap<>();
        for(String key: tick.keySet()){
        revMap.put(tick.get(key),key);
        }
        for(String key: tick.keySet())
        {
            if(!revMap.containsKey(key))
                return key;
        }
        return null;
        }
    public static void main(String[] args) {
        HashMap<String,String> Ticket=new HashMap<>();
        Ticket.put("Chennai","Benguluru");        
        Ticket.put("Mumbai", "Delhi")   ;     
        Ticket.put("Goa", "Chennai")   ;     
        Ticket.put("Delhi", "Goa")    ;   
        String start=getstart(Ticket) ;
        while (Ticket.containsKey(start)) {
            System.out.println(start);
            start=Ticket.get(start);
            
        }
        System.out.println(start);
    }
    
}
