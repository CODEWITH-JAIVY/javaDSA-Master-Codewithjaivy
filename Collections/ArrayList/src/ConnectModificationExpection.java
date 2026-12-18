
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ConnectModificationExpection {
    public static void main(String[] args) {
       List<Integer> list  =  new ArrayList<>() ;
       list.add(1) ;
       list.add(2) ;
       list.add(3) ;
       list.add(4) ;
   Iterator<Integer> iterator = list.iterator();

//      while(  iterator.hasNext() ) {
//          System.out.println(iterator.next());
//      }
        while ( iterator.hasNext() ) {
            int val = iterator.next() ;
            if(val == 3 ) {
                iterator.remove();
            }
            System.out.print (val + "  ");
        }
        System.out.println();
        for(int num  : list  ) {
            System.out.print (num + "  ");
        }

    }
}
