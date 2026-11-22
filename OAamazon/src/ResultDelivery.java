import java.util.*;

public class ResultDelivery {
    public static int secureMaximumDeliveries(List<Integer> deliveryLogs, int k) {
        int maxV = 0;
        for (int v : deliveryLogs) maxV = Math.max(maxV, v);
        if (maxV == 0) return 0;  // sab logs 0 hain

        // largest X dhundo jisse total pieces >= k ban sakein
        int lo = 1, hi = maxV, bestX = 0;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            long total = 0;

            for (int v : deliveryLogs) {
                total += v / mid;
            }

            if (total >= k) {
                bestX = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        int X = (bestX == 0) ? 1 : bestX;

        // pieces generate karo (balanced split) is X ke hisaab se
        List<Integer> pieces = new ArrayList<>();
        for (int v : deliveryLogs) {
            int m = v / X;
            if (m <= 0) continue;

            int base = v / m;
            int rem = v % m;

            for (int i = 0; i < m; i++) {
                pieces.add(base + (i < rem ? 1 : 0));
            }
        }

        // surplus ho to sabse bade k rakho, kam ho to 0 se pad karo
        pieces.sort(Collections.reverseOrder());
        if (pieces.size() > k) {
            pieces = new ArrayList<>(pieces.subList(0, k));
        }
        while (pieces.size() < k) {
            pieces.add(0);
        }

//        pieces.sort(Integer::compareTo);  // ascending
        Collections.sort(pieces);

        long secure = 0;
        for (int i = 0; i < k / 2; i++) {
            secure += pieces.get(i);
        }

        return (int) secure;
    }

    public static void main(String[] args) {
        List<Integer>deliveryLogs  = new ArrayList<>() ;
        deliveryLogs.add(3) ;
        deliveryLogs.add(5) ;
        deliveryLogs.add(9) ;
        deliveryLogs.add(6) ;
        int ans  = secureMaximumDeliveries(deliveryLogs , 4 ) ;
        System.out.println(ans);
    }
}
