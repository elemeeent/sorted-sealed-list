package test.sealed;

import main.sealed.AllowedInt;
import main.sealed.AllowedString;
import main.sealed.SortedLinkedList;

import java.util.List;
import java.util.Objects;

public class SealedSortedLinkedListTests {

    public static void main(String[] args) {
        // int tests
        testAllowedInt();
        testContains();
        testRemove();
        testClear();
        testGetFirstAndLast();

        // string tests
        testAllowedString();
        testContainsString();
        testRemoveString();
        testClearString();
        testGetFirstAndLastString();
    }

    private static void testAllowedInt() {
        SortedLinkedList<AllowedInt> actual = new SortedLinkedList<>();
        actual.add(new AllowedInt(10));
        actual.add(new AllowedInt(20));
        actual.add(new AllowedInt(7));
        actual.add(new AllowedInt(1));
        actual.add(new AllowedInt(2));
        actual.add(new AllowedInt(3));
        actual.add(new AllowedInt(4));
        actual.add(new AllowedInt(5));

        List<Integer> expected = List.of(1, 2, 3, 4, 5, 7, 10, 20);

        for (int i = 0; i < expected.size(); i++) {
            Integer exp = expected.get(i);
            Integer act = actual.getByIndex(i).value();
            if (!Objects.equals(act, exp)) {
                System.out.println(
                        "main.implementation.sealed.AllowedInt Test: " +
                                "Values from actual and expected are not equal for index: " + i + ". " +
                                "Actual: " + act + ". Expected: " + exp
                );
            }
        }
    }

    private static void testContains() {
        SortedLinkedList<AllowedInt> list = new SortedLinkedList<>();
        list.add(new AllowedInt(5));
        list.add(new AllowedInt(10));
        list.add(new AllowedInt(15));

        if (!list.contains(new AllowedInt(10))) {
            System.out.println("contains failed: expected true for value 10");
        }

        if (list.contains(new AllowedInt(99))) {
            System.out.println("contains failed: expected false for value 99");
        }
    }

    private static void testRemove() {
        SortedLinkedList<AllowedInt> list = new SortedLinkedList<>();
        list.add(new AllowedInt(5));
        list.add(new AllowedInt(10));
        list.add(new AllowedInt(15));

        boolean removed = list.remove(new AllowedInt(10));
        if (!removed || list.contains(new AllowedInt(10))) {
            System.out.println("remove failed: 10 should be removed");
        }

        boolean notRemoved = list.remove(new AllowedInt(99));
        if (notRemoved) {
            System.out.println("remove failed: 99 should not be found");
        }
    }

    private static void testClear() {
        SortedLinkedList<AllowedInt> list = new SortedLinkedList<>();
        list.add(new AllowedInt(1));
        list.add(new AllowedInt(2));
        list.add(new AllowedInt(3));
        list.clear();

        if (list.size() != 0) {
            System.out.println("clear failed: size should be 0");
        }

        if (list.contains(new AllowedInt(1))) {
            System.out.println("clear failed: list should be empty");
        }
    }

    private static void testGetFirstAndLast() {
        SortedLinkedList<AllowedInt> list = new SortedLinkedList<>();
        list.add(new AllowedInt(100));
        list.add(new AllowedInt(5));
        list.add(new AllowedInt(20));

        if (!Objects.equals(list.getFirst().value(), 5)) {
            System.out.println("getFirst failed: expected 5");
        }

        if (!Objects.equals(list.getLast().value(), 100)) {
            System.out.println("getLast failed: expected 100");
        }
    }

    private static void testAllowedString() {
        SortedLinkedList<AllowedString> actual = new SortedLinkedList<>();
        actual.add(new AllowedString("zebra"));
        actual.add(new AllowedString("apple"));
        actual.add(new AllowedString("lemon"));
        actual.add(new AllowedString("banana"));
        actual.add(new AllowedString("cherry"));
        actual.add(new AllowedString("grape"));
        actual.add(new AllowedString("kiwi"));

        List<String> expected = List.of("apple", "banana", "cherry", "grape", "kiwi", "lemon", "zebra");

        for (int i = 0; i < expected.size(); i++) {
            String exp = expected.get(i);
            String act = actual.getByIndex(i).value();
            if (!Objects.equals(act, exp)) {
                System.out.println(
                        "main.implementation.sealed.AllowedString Test: " +
                                "Values from actual and expected are not equal for index: " + i + ". " +
                                "Actual: " + act + ". Expected: " + exp
                );
            }
        }
    }

    private static void testContainsString() {
        SortedLinkedList<AllowedString> list = new SortedLinkedList<>();
        list.add(new AllowedString("cat"));
        list.add(new AllowedString("dog"));
        list.add(new AllowedString("elephant"));

        if (!list.contains(new AllowedString("dog"))) {
            System.out.println("contains failed: expected true for value 'dog'");
        }

        if (list.contains(new AllowedString("tiger"))) {
            System.out.println("contains failed: expected false for value 'tiger'");
        }
    }

    private static void testRemoveString() {
        SortedLinkedList<AllowedString> list = new SortedLinkedList<>();
        list.add(new AllowedString("x"));
        list.add(new AllowedString("y"));
        list.add(new AllowedString("z"));

        boolean removed = list.remove(new AllowedString("y"));
        if (!removed || list.contains(new AllowedString("y"))) {
            System.out.println("remove failed: 'y' should be removed");
        }

        boolean notRemoved = list.remove(new AllowedString("q"));
        if (notRemoved) {
            System.out.println("remove failed: 'q' should not be found");
        }
    }

    private static void testClearString() {
        SortedLinkedList<AllowedString> list = new SortedLinkedList<>();
        list.add(new AllowedString("a"));
        list.add(new AllowedString("b"));
        list.add(new AllowedString("c"));
        list.clear();

        if (list.size() != 0) {
            System.out.println("clear failed: size should be 0");
        }

        if (list.contains(new AllowedString("a"))) {
            System.out.println("clear failed: list should be empty");
        }
    }

    private static void testGetFirstAndLastString() {
        SortedLinkedList<AllowedString> list = new SortedLinkedList<>();
        list.add(new AllowedString("delta"));
        list.add(new AllowedString("alpha"));
        list.add(new AllowedString("charlie"));

        if (!Objects.equals(list.getFirst().value(), "alpha")) {
            System.out.println("getFirst failed: expected 'alpha'");
        }

        if (!Objects.equals(list.getLast().value(), "delta")) {
            System.out.println("getLast failed: expected 'delta'");
        }
    }

}
