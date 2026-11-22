import java.util.ArrayList;
import java.util.List;

public class FulfilMentArrayVala {
    public static  long getMinCost(List<Integer> costs ) {

        int n = costs.size();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = costs.get(i);
        }
        long mincost = Long.MAX_VALUE;

        int i = 0;
        while (i < n) {
            int j = i;
            while (j < n - 1 && arr[j] == arr[j + 1]) {
                j++;

            }
            long  currVal = arr[i];
            long  leftCost  = (i==0) ?0 : (long) (i * currVal  ) ;
            long rightCost  =  (j  == n-1  )  ? 0  : (long) (n -  j -1 ) * currVal  ;

        mincost  = Math.min(mincost  , leftCost + rightCost  ) ;
          i  =    j  +1   ;
        }
return  mincost  ;

    }

    public static void main(String[] args) {
        List<Integer> list  = new ArrayList<>( ) ;
        list.add(3 ) ;
        list.add(1) ;
        list.add(4) ;
        list.add(2) ;
        long ans  = getMinCost(list) ;
        System.out.println(ans );
    }
}
