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
    public int getDecimalValue(ListNode head) {

        ArrayList<Integer> list = new ArrayList<>();

        ListNode node = head;

        while (node != null) {
            list.add(node.val);
            node = node.next;
        }

        int len = list.size();
        double no = 0;

        for (int i = 0; i < list.size(); i++) {

            if (list.get(i) == 0) {
                continue;
            }

            else {
                no += Math.pow(2, len - i - 1);
            }
        }

        return (int) no;
    }
}