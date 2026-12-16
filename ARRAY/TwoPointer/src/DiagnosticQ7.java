public class DiagnosticQ7 {
    /*

    Interview priority: Very High
Problem — Find a Pair With Target Sum
Given a sorted integer array and a target,
 return the zero-based indices of two distinct elements whose sum equals the target.
 Constraints
- Array is already sorted in ascending order.
- Cannot use HashMap or HashSet.
- Cannot use nested loops.
- Return [-1, -1] if no pair exists.
- Target time complexity — O(n).
- Target auxiliary space — O(1), excluding the output.
     */

    public static int[] twoSum(int[] arr, int target) {

         int left   =  0  ;
         int right   = arr.length -1 ;
         while ( left < right  ) {
             long  sum  =  (long) arr[left] + arr[right] ;
             if(sum  == target  ) {
                 return  new int []  {left  , right  } ;
             } else if  ( sum  < target  ) {
                 left ++ ;
             }else  {
                 right  --  ;
             }
         }
return  new int [] {-1 , -1  }  ;
    }

}
