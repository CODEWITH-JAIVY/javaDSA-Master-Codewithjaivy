import java.util.Scanner;
import java.util.concurrent.BlockingDeque;

public class AmazonOASmallestBaseSegment {

    public static boolean canBuild(int copy, int segmentSize, int[] fre) {
         int required  = 0  ;
         for(int i  = 0  ; i< 26  ;  i ++ ) {
             if(fre[i] == 0  )  continue;

             required +=  (fre[i] + copy  -1  ) / copy  ;
             if(required > segmentSize ) return  false  ;
         }

        return true;
    }


    public String getSmallestBaseSegment(int segmentSize, String missingData) {
        int n = missingData.length();
        int fre[] = new int[26];

        for (char ch : missingData.toCharArray()) {
            fre[ch - 'a']++;
        }

        int low = 1;
        int high = n;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (canBuild(mid, segmentSize, fre)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        if (!canBuild(low, segmentSize, fre)) return "-1";

        int count = 0;
        int base[] = new int[26];
        for (int i = 0; i < n; i++) {
            base[i] += (fre[i] + low - 1) / low;
            count += base[i];
        }
        base[0] += segmentSize - count;

        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            while (base[i]-- > 0) {
                ans.append((char) (i + 'a'));
            }
        }
        return ans.toString();

    }
}