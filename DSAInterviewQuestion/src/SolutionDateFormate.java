public class SolutionDateFormate {
   public boolean isLeapYear(int year) {
       return (year % 4 == 0 )&&
               (year % 400 == 0 || year % 100 != 0 ) ;
   }
    public String probationDate(String joinDate, int days) {

        String  [] date = joinDate.split("-") ;
        int year = Integer.parseInt(date[0]) ;
        int month = Integer.parseInt(date[1]) ;
        int day  = Integer.parseInt(date[2]) ;

        day  += days  ;
         int months []  ={ 31,28,31,30,31,30,31,31,30,31,30,31 } ;
        while(true) {

            int maxDay  = months[month -1 ] ;

            if(month == 2 && isLeapYear(year)) {
                maxDay = 29  ;
            }
            if(day<= maxDay) break;

            day -= maxDay  ;
            month++ ;
            if(month > 12  ) {
                month = 1 ;
                year ++ ;
            }

        }
        return year+"-"+(month < 10 ? "0"+month :month ) +"-" + (day < 10 ? "0"+day : day ) ;

    }

    public static void main(String[] args) {

        SolutionDateFormate s = new SolutionDateFormate ();

        System.out.println(s.probationDate("2023-11-25", 45));
    }

}
