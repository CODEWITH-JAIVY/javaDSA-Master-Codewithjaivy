import java.io.*;
import java.util.*;

class Result {

    public static int secureMaximumDeliveries(int[] deliveryLogs, int k) {

        int safe = k / 2;
        int n = deliveryLogs.length;

        int[][] dp = new int[n + 1][k + 1];

        for (int[] row : dp)
            Arrays.fill(row, -1);

        dp[0][0] = 0;

        for (int i = 0; i < n; i++) {

            for (int used = 0; used <= k; used++) {

                if (dp[i][used] == -1)
                    continue;

                for (int parts = 1; used + parts <= k; parts++) {

                    int gain = Math.min(parts, safe) * (deliveryLogs[i] / parts);

                    dp[i + 1][used + parts] =
                            Math.max(dp[i + 1][used + parts],
                                    dp[i][used] + gain);
                }
            }
        }

        return dp[n][k];
    }

    public static void main(String[] args) {



           int k   = 4  ;
            int  deliveryLogs[] =  {  3 , 5 , 9 ,  6 } ;



        System.out.println(secureMaximumDeliveries(deliveryLogs, k));
    }
}