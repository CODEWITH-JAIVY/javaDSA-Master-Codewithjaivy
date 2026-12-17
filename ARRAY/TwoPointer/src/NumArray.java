import java.util.HashMap;
import java.util.Map;

class NumArray {
//   int [] arr  ;
//    public NumArray(int[] nums) {
//            this.arr  = nums  ;
//        // Preprocessing
//    }
//
//    public long sumRange(int left, int right) {
//       long  sum  = 0  ;
//        for(int i  = left  ;  i   <= right  ;  i++  ) {
//              sum  += arr[i] ;
//        }
//
//    return   sum       ;
//    }

    // optimize approach
    int arr []  ;
    int prefix  []  ;
     public  NumArray( int  [] arr  ) {
          this.arr  = arr  ;
           Map< Integer , Integer  > map  = new HashMap<>() ;

         int size = arr.length  ;
          prefix = new int[size] ;
         int sum  =  0  ;
         for(int i  = 0 ; i  < size  ;  i  ++ ) {
             sum  +=  arr[i]  ;
             prefix[i]  = sum  ;
         }
     }
     public  long sumRange  (int left , int right  ) {
        return  prefix[right] - prefix[left -1 ]  ;

     }
}