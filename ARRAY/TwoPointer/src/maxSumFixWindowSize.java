public class maxSumFixWindowSize   {
    public static long maxSum(int[] arr, int k) {
      int  windowSum = 0  ;
       for(int i  = 0  ;  i  < k  ;  i ++ ) {
           windowSum  += arr[i]  ;
       }
       long maxSum  = Integer.MIN_VALUE  ;
       int left  = 0  ;
       int right  =  k  ;
       while ( right  < arr.length ) {
            windowSum +=  arr[right] ;
            windowSum -= arr[left] ;
            left ++ ;
            if(maxSum < windowSum ) {
                maxSum  = windowSum  ;
            }
            right ++ ;
       }
       return maxSum  ;
    }

    public static void main(String[] args) {
      int  []    arr = {2, 1, 5, 1, 3, 2};
        int  k = 3;
        long ans =  maxSum(arr, k  ) ;
        System.out.println (ans);
    }
}
