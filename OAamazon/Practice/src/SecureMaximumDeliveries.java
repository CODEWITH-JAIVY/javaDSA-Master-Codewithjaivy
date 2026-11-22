import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SecureMaximumDeliveries {

    public static int secureMaximumDeliveries(List<Integer> deliveryLogs, int k)  {
        int max = 0  ;

        for(int val  : deliveryLogs  ) {
            max  = Math.max(max   , val  ) ;
        }
          if (max  == 0  ) return 0  ;

        int low    = 1 ;
        int high  = max  ;
        int best  = 0  ;

        while(low  <= high  ) {
            int mid  =  low  +  (  high  - low   ) / 2   ;
             int total  = 0  ;
            for(int val  : deliveryLogs  ) {
                total  += val / mid  ;
            }
            if(total  >= k  ) {
                best = mid  ;
                low = mid + 1  ;
            }else  {
                high = mid -1  ;
            }
        }
        int x  = ( best == 0 ) ? 1  : best  ;

        List<Integer>pices = new ArrayList<>() ;

        for(int val  : deliveryLogs  ) {
            int m  = val / x  ;
            if(m ==  0  ) continue;  ;

            int base = val  / m  ;
            int rem  = val   % m  ;

            for(int i  =0  ;  i<  m  ; i++ ) {
              pices.add(base + ( i < rem   ?   1  :  0  )) ;
            }
        }
        pices.sort(Collections.reverseOrder() );

        if(pices.size() > k  ) {
            pices = new ArrayList<>(pices.subList(0  , k )) ;
        }
        while(pices.size() < k  ) {
            pices.add(0 ) ;
        }

        Collections.sort(pices);
        int sequre = 0  ;
        for(int i  = 0  ;  i < k/2  ; i++ ) {
            sequre  += pices.get(i) ;
        }
        return  sequre  ;
    }

    public static void main(String[] args) {
        List<Integer> list  = new ArrayList<>() ;
        list.add(3) ;
        list.add(5) ;
        list.add(9) ;
        list.add(6) ;
        int ans  =  secureMaximumDeliveries( list  , 4 ) ;
        System.out.println(ans);
    }
}
