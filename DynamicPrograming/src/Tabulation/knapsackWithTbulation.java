package Tabulation;

public class knapsackWithTbulation {
    public static  int refknapsack(int []val ,  int wt[] , int w ,int n ,  int dp[][]  ) {
        // dp initialization
        for(int i  = 0  ; i  <= n  ;  i++ ) {
            for(int j  = 0  ;   j  <= w  ; j++  ) {
                dp[i][j] =  0    ;
            }
        }

        for(int i  = 1   ; i  <= n  ;  i++ ) {
            for(int j  = 1  ;  j <= w  ;  j++ ) {

                int include = 0  ;
                int exclude =  0  ;

                if(wt[i -1 ] <= j   ) {
                    include  = val[i-1] +  dp[i-1][ j - wt[i-1]] ;
                }
                exclude  =  dp[i-1][j]  ;
                dp[i][j]  = Math.max(include , exclude  ) ;
            }
        }
   return  dp[n][w] ;


    }
    public static  int knapSack(int [] val  , int []wt , int W  ) {
        int n = val.length  ;
        int  [][] dp  = new int[n +1  ][W + 1 ] ;

        return refknapsack(val , wt , W , n , dp ) ;
    }

    public static void main(String[] args) {
        int val [] = new int [] {60,100, 120  } ;
         int wt []  = new int [] {10 ,  20 , 30 } ;
         int ans  = knapSack(val , wt , 50  ) ;
        System.out.println(ans );


    }
}
