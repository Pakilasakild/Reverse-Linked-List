import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        System.out.println(head);
        System.out.println(reverseList(head));
        System.out.println(optimalReverseList(head));
    }

    public static ListNode reverseList(ListNode head) {
        ArrayList<Integer> arr = new ArrayList<>();

        while (head != null) {
            arr.add(head.val);
            head = head.next;
        }
        if (arr.isEmpty()) {
            return null;
        }
        ListNode n = new ListNode();
        ListNode e = n;
        for (int i = arr.size() - 1; i >= 0; i--) {
            n.next = new ListNode(arr.get(i));
            n = n.next;
        }
        return e.next;
    }

    public static ListNode optimalReverseList(ListNode head) {
        ListNode prev = null;
        while (head != null) {
            ListNode next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
    }
}