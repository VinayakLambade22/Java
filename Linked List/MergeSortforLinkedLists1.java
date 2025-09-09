class MergeSortforLinkedLists1 { // Leetcode 148 and also GFG
    static class ListNode {
        int val;
        ListNode next;
        
        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    public ListNode getMiddle(ListNode head) {
        ListNode slow = head, fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public ListNode merge(ListNode p1, ListNode p2) {
        ListNode head = new ListNode(-1);
        ListNode tail = head;

        while (p1 != null && p2 != null) {
            if (p1.val <= p2.val) {
                tail.next = p1;
                p1 = p1.next;
            } else {
                tail.next = p2;
                p2 = p2.next;
            }
            tail = tail.next;
        }

        if (p1 == null) tail.next = p2;
        else tail.next = p1;

        return head.next;
    }

    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) return head;

        ListNode mid = getMiddle(head);
        ListNode midNext = mid.next;
        mid.next = null;

        ListNode p1 = sortList(head);
        ListNode p2 = sortList(midNext);
        return merge(p1, p2);
    }

    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        MergeSortforLinkedLists1 sorter = new MergeSortforLinkedLists1();

        // Creating an unsorted linked list: 4 -> 2 -> 1 -> 3 -> null
        ListNode head = new ListNode(4);
        head.next = new ListNode(2);
        head.next.next = new ListNode(1);
        head.next.next.next = new ListNode(3);

        System.out.println("Before Sorting:");
        printList(head);

        // Sorting the linked list
        head = sorter.sortList(head);

        System.out.println("After Sorting:");
        printList(head);
    }
}