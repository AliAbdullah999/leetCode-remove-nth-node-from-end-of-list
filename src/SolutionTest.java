import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SolutionTest {

    private final Solution solution = new Solution();

    // Helper method to build a linked list from array
    private ListNode buildList(int[] values) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        for (int val : values) {
            current.next = new ListNode(val);
            current = current.next;
        }
        return dummy.next;
    }

    // Helper method to convert linked list to array
    private int[] toArray(ListNode head) {
        java.util.List<Integer> list = new java.util.ArrayList<>();
        while (head != null) {
            list.add(head.val);
            head = head.next;
        }
        return list.stream().mapToInt(i -> i).toArray();
    }

    @Test
    void testExample1() {
        ListNode head = buildList(new int[]{1,2,3,4,5});
        ListNode result = solution.removeNthFromEnd(head, 2);
        assertArrayEquals(new int[]{1,2,3,5}, toArray(result));
    }

    @Test
    void testExample2() {
        ListNode head = buildList(new int[]{1});
        ListNode result = solution.removeNthFromEnd(head, 1);
        assertArrayEquals(new int[]{}, toArray(result));
    }

    @Test
    void testExample3() {
        ListNode head = buildList(new int[]{1,2});
        ListNode result = solution.removeNthFromEnd(head, 1);
        assertArrayEquals(new int[]{1}, toArray(result));
    }

    @Test
    void testRemoveHeadInLongerList() {
        ListNode head = buildList(new int[]{10,20,30,40});
        ListNode result = solution.removeNthFromEnd(head, 4); // remove first element
        assertArrayEquals(new int[]{20,30,40}, toArray(result));
    }

    @Test
    void testRemoveLastNode() {
        ListNode head = buildList(new int[]{5,6,7});
        ListNode result = solution.removeNthFromEnd(head, 1); // remove last
        assertArrayEquals(new int[]{5,6}, toArray(result));
    }
}
