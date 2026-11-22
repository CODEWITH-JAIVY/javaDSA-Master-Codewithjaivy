public class Main {

    public static void main(String[] args) {

        test(4, "abacbca");
        test(3, "aabaabba");
        test(2, "aaaa");
        test(2, "ab");
        test(5, "abc");
        test(2, "aavvaav");
    }

    static void test(int segmentSize, String missingData) {

        System.out.println("---------------------------------------");
        System.out.println("segmentSize = " + segmentSize);
        System.out.println("missingData = " + missingData);

        String ans = Solution1.getSmallestBaseSegment(segmentSize, missingData);

        System.out.println("Answer = " + ans);
        System.out.println();
    }
}
