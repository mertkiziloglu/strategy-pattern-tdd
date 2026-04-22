package com.mert.interview.section01_datastructures.case02_reverse_linkedlist;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LinkedListReverserTest {

    private final LinkedListReverser reverser = new LinkedListReverser();

    @Test
    @DisplayName("Iteratif: bos liste null doner")
    void iterativeEmpty() {
        assertThat(reverser.reverseIterative(null)).isNull();
    }

    @Test
    @DisplayName("Iteratif: tek dugumlu liste ayni kalir")
    void iterativeSingleNode() {
        ListNode head = new ListNode(42);
        ListNode result = reverser.reverseIterative(head);

        assertThat(toList(result)).containsExactly(42);
        assertThat(result.next).isNull();
    }

    @Test
    @DisplayName("Iteratif: coklu dugumler ters cevrilir")
    void iterativeMultipleNodes() {
        ListNode head = build(1, 2, 3, 4, 5);
        ListNode result = reverser.reverseIterative(head);

        assertThat(toList(result)).containsExactly(5, 4, 3, 2, 1);
    }

    @Test
    @DisplayName("Recursive: bos liste null doner")
    void recursiveEmpty() {
        assertThat(reverser.reverseRecursive(null)).isNull();
    }

    @Test
    @DisplayName("Recursive: tek dugumlu liste ayni kalir")
    void recursiveSingleNode() {
        ListNode head = new ListNode(7);
        ListNode result = reverser.reverseRecursive(head);

        assertThat(toList(result)).containsExactly(7);
        assertThat(result.next).isNull();
    }

    @Test
    @DisplayName("Recursive: coklu dugumler ters cevrilir")
    void recursiveMultipleNodes() {
        ListNode head = build(1, 2, 3, 4, 5);
        ListNode result = reverser.reverseRecursive(head);

        assertThat(toList(result)).containsExactly(5, 4, 3, 2, 1);
    }

    @Test
    @DisplayName("Iteratif ve recursive ayni ciktiyi uretir")
    void iterativeAndRecursiveAgree() {
        ListNode iterativeResult = reverser.reverseIterative(build(10, 20, 30, 40));
        ListNode recursiveResult = reverser.reverseRecursive(build(10, 20, 30, 40));

        assertThat(toList(iterativeResult)).isEqualTo(toList(recursiveResult));
    }

    private static ListNode build(int... values) {
        ListNode dummy = new ListNode();
        ListNode curr = dummy;
        for (int v : values) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;
    }

    private static List<Integer> toList(ListNode head) {
        List<Integer> out = new ArrayList<>();
        ListNode curr = head;
        while (curr != null) {
            out.add(curr.val);
            curr = curr.next;
        }
        return out;
    }
}
