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
    public ListNode insertionSortList(ListNode head) {

        ListNode temp = head;

        List<Integer> list = new ArrayList<>();

        while(temp != null){
            list.add(temp.val);
            temp = temp.next;
        }
        Collections.sort(list);

        int n = list.size();

        ListNode li = new ListNode(0);
        ListNode tem = li;

        for(int i = 0; i < n; i++){
            tem.next = new ListNode(list.get(i));
            tem = tem.next;
        }
        return li.next;
        
    }
}