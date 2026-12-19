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
    public ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode temp = head;
        while(temp != null){
            ListNode nextNode = temp.next;
            temp.next = prev;
            prev = temp;
            temp = nextNode;
        }
        return prev;
    }
    public boolean isPalindrome(ListNode head) {
        if(head == null || head.next == null) return true;
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode secondhead = reverse(slow);
        ListNode secondheadcopy = secondhead;
        ListNode firsthead = head;
        boolean isPalin = true;
        while(secondhead != null){
            if(firsthead.val != secondhead.val){
                isPalin = false;
                break;
            }
            firsthead = firsthead.next;
            secondhead = secondhead.next;
        }
        reverse(secondheadcopy);
        return isPalin;
    }
}