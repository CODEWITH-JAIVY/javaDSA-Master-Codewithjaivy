package Knapsack;

import java.util.Arrays;

public class knapsacWithMemoiztion {

    public static  int knapsackRec(int W , int []val ,int [] wt ,int  n ,int [][] dp )  {
        if(W==0 ||   n ==0  ) return  0  ;

        if(dp[n][W] != -1 ) {
            return  dp[n][W] ;
        }

        int include  = 0  ;
        int exclude  = 0  ;

        if(wt[n-1] <= W ) {
            include  = val[n-1] + knapsackRec(W - wt[n-1] , val , wt , n- 1 , dp ) ;
        }
        exclude = knapsackRec(W , val , wt , n-1 , dp  ) ;

        dp[n][W] = Math.max(include , exclude  ) ;

        return  dp[n][W] ;
    }
    public static  int maxvalue ( int W , int []val  ,  int []wt ) {
        int n  = val.length  ;
        int dp[][] = new int [n+1][W+1] ;

        for(int arr[] : dp ) {
            Arrays.fill(arr , -1 );
        }

        return  knapsackRec(W , val , wt , n , dp ) ;
    }

    public static void main(String[] args) {
        int w  = 4  ;
        int [] val   = new int [] {3,10,4,5} ;
        int [] wt  = new int [] {1,2,1,2} ;
        int ans  = maxvalue(w , val , wt ) ;
        System.out.println(ans);
    }
}
