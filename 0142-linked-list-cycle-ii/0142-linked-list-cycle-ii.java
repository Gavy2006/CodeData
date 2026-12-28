public class Solution {
    public ListNode detectCycle(ListNode head) {
        
        boolean exist = false ;
        ListNode slow = head ;
        ListNode fast = head ;

        while(fast != null && fast.next != null){

            slow = slow.next ;
            fast = fast.next.next ;

            if(slow == fast){
                exist = true ;
                break ;
            }
        }

       
       if(exist){

       fast = head ;

        while(fast != slow){
           
           fast = fast.next ;
           slow = slow.next ;
        }

        return fast ;
       }
        return null ;
    }
}