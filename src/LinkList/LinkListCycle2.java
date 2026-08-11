package LinkList;

import java.util.HashSet;
import java.util.Set;

public class LinkListCycle2 {



    public static void main(String[] args) {

    }
    class ListNode {
    int val;
     ListNode next;
      ListNode(int x) {
          val = x;
          next = null;
      }
      public static  ListNode detectCycle(ListNode head) {
         Set<ListNode> set = new HashSet<>();
         ListNode curr =  head;
         while(curr != null){
             if(set.contains(curr)){
                 return curr;
             }
             set.add(curr);
             curr = curr.next;
         }
         return null;

        }
    }
}
