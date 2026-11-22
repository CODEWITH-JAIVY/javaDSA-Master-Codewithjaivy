import com.sun.jdi.event.StepEvent;

public class Solution1 {
//    public static String getSmallestBaseSegment(int segmentSize, String missingData) {
//
//        int freq []   = new int [26] ;
//       for(char ch  : missingData.toCharArray() ) {
//           freq[ch - 'a'] ++ ;
//       }
//
//
//       int start  = 0  ;
//       int end  = missingData.length()  ;
//
//       while(start  < end ) {
//           int mid  = start + (end  - start  )  / 2  ;
//
//           if(canBuild ( mid , segmentSize  , freq  )) {
//               end   = mid  ;
//           }else  {
//               start   = mid  + 1  ;
//           }
//       }
//
//
//       if ( ! canBuild(start , segmentSize , freq )) return  "-1" ;  // edge case
//
//        int baseAns[]  = new int [26] ;
//        int count  =  0  ;
//
//        for(int  i  =0 ; i   < 26 ; i++   ) {
//            if(freq[i] == 0 ) continue;
//
//            baseAns[i] += (freq[i] + start -1 ) / start  ;
//            count  += baseAns[i]  ;
//
//        }
//
//        baseAns[0]  += segmentSize  - count  ;
//
//        StringBuilder ans  = new StringBuilder() ;
//        for(int i  =0  ;  i  < 26 ;  i++  ) {
//            while(baseAns[i] --  >  0  ) {
//                ans.append((char) ('a' + i ) )  ;
//            }
//        }
//        return ans.toString()  ;
//    }
//
//    public static  boolean canBuild(int copy  , int  segmentSize  , int freq[] ) {
//         // copy   mid hia  have to cheak
//          int requied  = 0  ;
//        for(int i  = 0  ;  i < 26  ;    i ++ ) {
//             if (freq[i]  ==  0  ) continue;
//            requied  += (freq[i] + copy -1 ) / copy  ;
//
//            if(requied  >   segmentSize ) return  false   ;
//        }
//        return  true  ;
//    }

    public static String getSmallestBaseSegment(int segmentSize, String missingData) {
        int n = missingData.length() ;
        int  [] fre =   new int  [26 ]  ;
        for( char  ch  : missingData.toCharArray()   ) {
            fre[ch - 'a'] ++ ;
        }
        int low  =  1  ;
        int high  = n  ;
        while (low  < high  ) {
            int mid  =  low  +  (high  - low ) /  2  ;

            if(canBuild ( mid  ,  segmentSize  , fre )) {
                high  = mid  ;
            }else  {
                low  = mid  +1  ;
            }
        }
        if(! canBuild(low , segmentSize  , fre  )) return  "-1" ;

        int base  []  = new int  [26] ;
        int count  = 0  ;
        for(int i  =0  ;  i  < 26  ; i ++  ) {
             if ( fre[i]  == 0  ) continue;  ;
            base[i] = (fre[i]  + low -1 ) / low  ;
            count  += base[i]  ;
        }
        base[0]  += segmentSize - count  ;

        StringBuilder  ans   = new StringBuilder() ;

        for(int i  = 0  ; i < 26   ; i ++  ) {
            while(base[i] --  > 0  ) {
                ans.append ((char)(i + 'a' ) );
            }
        }
        return  ans.toString()  ;
    }

    public static boolean canBuild(int copy, int segmentsize, int [] fre) {
        int required = 0  ;

        for(int f  : fre ) {
            required  += (f + copy - 1  ) / copy  ;
            if(required > segmentsize){
                return false  ;
            }
        }
        return  true  ;
    }
}
