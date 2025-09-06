import java.util.ArrayList;
import java.util.List;

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head.next == null)
            return null;
        List<ListNode> pointers = new ArrayList<>();
        ListNode resHead = head;
        while (true) {
            pointers.add(head);
            head = head.next;
            if (head == null)
                break;
        }

        if (n >= pointers.size()) { // remove first element
            resHead = resHead.next;
            return resHead;
        }
        ListNode nodeBefore = pointers.get(pointers.size() - n - 1);
        nodeBefore.next = nodeBefore.next.next;
        return resHead;
    }
}



class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}
