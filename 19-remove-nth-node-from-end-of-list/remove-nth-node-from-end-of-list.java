/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
    ListNode fast=head, slow=head;
         for(int i=0;i<n;i++){
            fast=fast.next;
         }

         if(fast==null)
         return head.next;

         while(fast.next!=null)
         {
            slow=slow.next;
            fast=fast.next;
         }
        slow.next=slow.next.next;

    //  if(head==null || head.next==null) return null;

    //  ListNode temp=head;
    //       int count=0;
    //     while(temp!=null)
    //     {
    //       count++;
    //       temp=temp.next;
    //     }
        
    //     if(count==n){
    //     return head.next;
    //     }

    //        temp=head;
    //        int res=count-n;
    //        while(temp!=null)
    //        {
    //         res--;
    //         if(res==0)   // condition to get out of the loop as res =0 ur temp wont move after 3
    //         {
    //             break;
    //         }
    //         temp=temp.next;
    //        }
    //        temp.next=temp.next.next;

           return head;
    }
}