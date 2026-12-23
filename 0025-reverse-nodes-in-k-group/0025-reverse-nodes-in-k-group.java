
class Solution {
    public ListNode reverse(ListNode head, int k) {
        ListNode curr = head;
        ListNode prev = null;

        int n = 0;

        while (n < k) {
            ListNode forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;
            n++;
        }

        // Connect the old group head (now tail)
        // to the remaining linked list.
        head.next = curr;

        return prev;
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        int size = 0;
        ListNode temp = head;

        while (temp != null) {
            size++;
            temp = temp.next;
        }

        int n = size / k;

        ListNode curr = head;
        ListNode prevTail = null;
        ListNode newHead = head;

        for (int i = 0; i < n; i++) {

            ListNode groupHead = curr;

            ListNode nextGroup = curr;
            for (int j = 0; j < k; j++) {
                nextGroup = nextGroup.next;
            }

            ListNode reversedHead = reverse(groupHead, k);

            if (prevTail == null) {
                newHead = reversedHead;
            } else {
                prevTail.next = reversedHead;
            }

            prevTail = groupHead;
            curr = nextGroup;
        }

        return newHead;
    }
}
