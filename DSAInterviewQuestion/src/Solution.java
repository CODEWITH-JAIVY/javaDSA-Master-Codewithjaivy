import java.util.*;

public class Solution {
   /*input  :- [ "error" , "error" , "error" , "info" , "info" ,  "gen" ]  ,
     output [ "error (3) " , "info(2) , "gen(1) ] solution in java
     maintain insertion order
    */
    public String [] count (String [] str ) {
        Map<String , Integer > map  = new LinkedHashMap<>() ;
        for(String sr  : str ) {
            map.put(sr , map.getOrDefault(sr ,  0   ) +1  ) ;
        }
        List<String> list = new ArrayList<>() ;
        for(Map.Entry<String , Integer> entry : map.entrySet()) {
            list.add(entry.getKey() +"(" + entry.getValue() + ")") ;
        }
       return list.toArray(new String[0]) ;
    }

    public static void main(String[] args) {
        Solution s = new Solution() ;
        String [] str  =   { "error" , "error" , "error" , "info" , "info" ,  "gen" } ;
         String [] ans  =  s.count( str ) ;
        System.out.println(Arrays.toString(ans));
    }
}
