package Domtac;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IerationProblem {
    public static void main(String[] args) {
        List<Integer> list  = new ArrayList<>() ;
        list.add(1)  ;
        list.add(2) ;
        list.add(3) ;
        list.add(5) ;
        list.add(6)   ;
        // how to Resolve this

        Iterator<Integer> itr = list.iterator();
        while(itr.hasNext()) {
            Integer next = itr.next();
            if(next == 3 ) {
                itr.remove();
            }
        }

//        for(int val  : list ) {
//            System.out.println(val);
//             if(val != 3   ) {
//                 list.remove(val);
//             }
//        }
//         for(int i = 0  ;  i  <  list .size()  ;  i  ++ ) {
//             if(list.get(i) == 1 ) list.remove(list.get(i)) ;
//         }
        for(int val  : list   ) {
            System.out.println(val);
        }
    }
}
