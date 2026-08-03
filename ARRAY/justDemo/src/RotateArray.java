public class RotateArray {

    public static  void reverse(int []  nums , int left , int right ) {
        while (left < right ) {
            int temp  = nums[left] ;
             nums[left] = nums[right] ;
               nums[right] = temp  ;
               left++ ;
               right --  ;
        }
    }
    public static int [] rorateAray( int [] nums  , int k   ) {
        int n =  nums.length -1   ;
        if  ( n < k  ) {
            k  = k  %  n  ;
        }
        reverse ( nums  , 0  , n   ) ;
        reverse ( nums , 0   ,  k - 1  ) ;
        reverse ( nums ,  k , n  ) ;

        return  nums ;

    }

    public static void main(String[] args) {
        int  []  nums  =  { 1,2,3,4,5,6,7,8,9} ;
        int  [] ans  =  rorateAray(nums  , 15  ) ;
        for(int val  : ans  ) {
            System.out.print (val + " " );
        }
    }
}
