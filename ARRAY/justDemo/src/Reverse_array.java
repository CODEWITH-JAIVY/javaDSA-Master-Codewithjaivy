//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Reverse_array {
    public static  int [] reverse ( int arr [] ) {
        int left  = 0 ;
        int right  = arr.length -1  ;
        while(left < right ) {
            int temp  = arr[left ] ;
            arr[left] = arr[right] ;
            arr[right] = temp  ;
            right --  ;
            left ++ ;
        }
        return arr  ;
    }
    public static void main(String[] args) {
       int []  arr  =  { 1,2,3,4,5,6,7,8,9,10 } ;
         int [] ans = reverse(arr) ;
         for(int val : ans  ) {
             System.out.print(val + " " );
         }


    }
}