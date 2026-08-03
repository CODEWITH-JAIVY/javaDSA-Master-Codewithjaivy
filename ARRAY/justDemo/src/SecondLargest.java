public class SecondLargest {

    public  static  int secondLargest (int num  []  ) {
        int first = 0;
        int second = 0;

        for (int val  :  num  )  {
            if ( val  > first  ) {
                second  = first  ;
                first = val ;
            }
        }
        return  second  ;
    }

    public static void main(String[] args) {
        int [] num  =  { 1 , 2,3,4,5,6,7} ;
        int ans  = secondLargest(num) ;
        System.out.println(ans);
    }
}
