public class SinglylinkList {
    Node head  = null ;

     // Insetion Operation

    public void inset (int val  ) {
        Node newNode = new Node(val) ;

        // if Head is null than inset At the beging
        if(head == null) {
            head = newNode  ;
            return;
        }
        Node temp = head ;
        while (temp.next != null  ) {
            temp = temp.next ;
        }
        // inset At the end
        temp.next = newNode  ;
    }
    // Delation Opetaion
     public void deleteFromBeging() {
        //delete from the begeing
        if(head == null ) {
            System.out.println("LinkList is Empty  ");
            return;
        }
        head  = head.next ;
     }

     // Delete From the Postion n
     public void deleteFromMiddle (int n  ) {
      if(head == null && n < 0 ) {
          System.out.println("LinkedList is Empty ");
          return;
      }
      int i  = 0  ;
      Node temp   = head  ;
      while (i < n -1  && temp.next != null   ) {
          temp  = temp.next  ;
          i++ ;
      }
      temp.next = temp.next .next  ;

     }

     public void display() {
        Node temp  = head  ;
        while (temp != null  ) {
            System.out.print (temp.val +"-> " );
            temp = temp.next  ;
        }
         System.out.println("NULL");
     }

     public void    reverseList ()    {
        Node prev =  null  ;
        Node curr = head  ;
        while (curr != null  ) {
            Node next = curr.next  ;
            curr.next = prev ;
            prev = curr  ;
            curr = next  ;
        }
         head  = prev   ;
     }
    public static void main(String[] args) {
      SinglylinkList s = new SinglylinkList() ;
      s.inset(1);
      s.inset(2);
      s.inset(3);
      s.inset(4);
      s.display () ;
//      s.deleteFromBeging();
//       s.display() ;
       s.deleteFromMiddle( 2  );
       s.display();
       s.reverseList();
       s.display();
    }

}
