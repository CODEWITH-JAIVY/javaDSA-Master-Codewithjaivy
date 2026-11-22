
import java.util.ArrayList;
import java.util.List;

public class FulfillmentStationArray {
    public static long getMinCost(List<Integer> costs){

         int n =  costs.size()  ;
        long mincot = Long.MAX_VALUE  ;
         int arr []  = new int [n]  ;
         for(int i  = 0  ;  i  < n  ;  i++  ) {
             arr[i]  = costs.get(i) ;
         }
         int    i  = 0  ;
        while(i   < n   ) {
            int j =  i  ;
            while(j  < n-1  && arr[j] == arr[j+1]) {
                j++;
            }

            long leftCost  =  (i == 0  ) ?  0  : (long)(arr[i] * i  ) ;
            long rightCost  =  (j == n-1  ) ?  0  : (long)(n -1 - i ) *arr[i]  ;
            mincot  = Math.min(mincot  , leftCost + rightCost  ) ;

            i  =  j+1 ;
        }


        return mincot  ;
    }

    public static void main(String[] args) {
        List<Integer>list  = new ArrayList<>() ;
        list.add(3) ;
        list.add(5) ;
        list.add(6) ;
        list.add(9) ;

         long ans  =  getMinCost(list) ;
        System.out.println(ans);
    }
}
