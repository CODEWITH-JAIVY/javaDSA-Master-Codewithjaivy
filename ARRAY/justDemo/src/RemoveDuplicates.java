import java.util.Arrays;

public class RemoveDuplicates {
     public static  int  [] removeDuplicate  (int  []  nums  ) {
         Arrays.sort(nums);
         int i  = 0  ;
         for(int  j  = 1; j  < nums.length   ;   j  ++ ) {
             if(nums[i] != nums[j] ) {
               i++ ;
                 nums[i]  = nums[j] ;
             }
         }
         int ans   []   = new int  [ i+ 1 ] ;
         for(int k =0  ; k <= i  ; k ++ ) {
             ans[k] = nums[k] ;
         }
         return ans  ;
     }

    public static void main(String[] args) {
        int nums  []   = { 1,1,1,2,3,4,5,65,5,8} ;
        int ans  []  = removeDuplicate( nums )   ;

        for(int val  : ans ) {
            System.out.print( val  + " ");

        }
    }
}
