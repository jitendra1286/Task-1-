class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}


class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {

        // Agar list empty ya single node ho
        if (head == null || head.next == null) {
            return null;
        }

        // Step 1: Size count karo
        int size = 0;
        ListNode curr = head;
        while (curr != null) {
            curr = curr.next;
            size++;
        }

        // Step 2: Agar n == size ho (first node delete)
        if (n == size) {
            return head.next;
        }

        // Step 3: index (from start) nikalna jaha se delete karna hai
        int indexToSearch = size - n;
        ListNode prev = head;
        int i = 1; // prev ko us node tak le jaenge jo delete hone wali node ke just pehle hai
        while (i < indexToSearch) {
            prev = prev.next;
            i++;
        }

        // Step 4: Node ko delete karna
        prev.next = prev.next.next;

        return head;
    }
}
