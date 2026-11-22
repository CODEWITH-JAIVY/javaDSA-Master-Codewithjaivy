import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class ResultOfDeliveryProblem   {
    public static int secureMaximumDeliveries(List<Integer> deliveryLogs, int k) {
        int maxV  = 0  ;
        for(int val  : deliveryLogs ) {
            maxV  = Math.max(maxV  , val ) ;
        }
        if(maxV==0 )  return  0  ;

        int low  = 1 ;
        int high  = maxV  ;
         int best  =  0  ;
        while(low < high ){
            int mid  = low + ( high  - low ) ;

            int total = 0  ;
            for(int val  : deliveryLogs  ) {
                total += val /  mid  ;
            }
            if(total >= k ) {
                best = mid  ;
                low   = mid  + 1  ;
            }else {
                high = mid -1  ;
            }
        }
          int XBest = (best == 0 ) ? 0  : best  ;

        List<Integer> piceList  = new ArrayList<>() ;
        for(int val  : deliveryLogs  ) {
            int m  = val  / XBest  ;
            if(m == 0  ) continue;

            int base  = val  / m  ;
            int rem   = val  % m  ;

            for(int i =0  ;  i  <  m  ; i ++ ) {
                piceList.add(base + (i < rem ? 0  : 1 )) ;
            }

        }
       piceList.sort(Collections.reverseOrder() );

        if(piceList.size() > k  ) {
            piceList  = new ArrayList<>(piceList.subList(0 , k )) ;
        }
        while (piceList.size() < k  ) {
            piceList.add(0 ) ;
        }

        Collections.sort(piceList);
        int secure = 0  ;
        for(int i  =0  ;  i  < k / 2  ;   i++ ) {
            secure  += piceList.get(i) ;
        }
        return  secure  ;
    }

    public static void main(String[] args) {
        List<Integer> list  = new ArrayList<>() ;
        list.add(3) ;
        list.add(5) ;
        list.add(9) ;
        list.add(6) ;
        int ans = secureMaximumDeliveries(list  , 4 ) ;
        System.out.println(ans);
    }
}
