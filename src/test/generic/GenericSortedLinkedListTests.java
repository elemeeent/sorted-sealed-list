package test.generic;

import main.generic.SortedLinkedList;

import java.util.ArrayList;
import java.util.List;

public class GenericSortedLinkedListTests {

    public static void main(String[] args) {
        // Integer tests
        testAddInteger();
        testRemoveInteger();
        testGetByIndexInteger();
        testGetFirstInteger();
        testGetLastInteger();
        testContainsInteger();
        testClearInteger();
        testIteratorInteger();

        // String tests
        testAddString();
        testRemoveString();
        testGetByIndexString();
        testGetFirstString();
        testGetLastString();
        testContainsString();
        testClearString();
        testIteratorString();

        // Type safety test
        testTypeEnforcement();
    }

    private static void testAddInteger() {
        SortedLinkedList<Integer> list = new SortedLinkedList<>();
        list.add(10);
        list.add(1);
        list.add(20);
        list.add(5);

        List<Integer> expected = List.of(1, 5, 10, 20);
        for (int i = 0; i < expected.size(); i++) {
            if (!expected.get(i).equals(list.getByIndex(i))) {
                System.out.println("FAIL [addInteger]: index " + i);
            }
        }
    }

    private static void testRemoveInteger() {
        SortedLinkedList<Integer> list = new SortedLinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        boolean removed = list.remove(2);
        if (!removed || list.contains(2)) {
            System.out.println("FAIL [removeInteger]: 2 not removed properly");
        }
    }

    private static void testGetByIndexInteger() {
        SortedLinkedList<Integer> list = new SortedLinkedList<>();
        list.add(100);
        list.add(50);
        list.add(150);

        if (!list.getByIndex(0).equals(50)) {
            System.out.println("FAIL [getByIndexInteger]: index 0 != 50");
        }
        if (!list.getByIndex(2).equals(150)) {
            System.out.println("FAIL [getByIndexInteger]: index 2 != 150");
        }
    }

    private static void testGetFirstInteger() {
        SortedLinkedList<Integer> list = new SortedLinkedList<>();
        list.add(3);
        list.add(1);
        list.add(2);
        if (!list.getFirst().equals(1)) {
            System.out.println("FAIL [getFirstInteger]: expected 1");
        }
    }

    private static void testGetLastInteger() {
        SortedLinkedList<Integer> list = new SortedLinkedList<>();
        list.add(3);
        list.add(1);
        list.add(5);
        if (!list.getLast().equals(5)) {
            System.out.println("FAIL [getLastInteger]: expected 5");
        }
    }

    private static void testContainsInteger() {
        SortedLinkedList<Integer> list = new SortedLinkedList<>();
        list.add(7);
        list.add(8);
        if (!list.contains(7)) {
            System.out.println("FAIL [containsInteger]: 7 should be present");
        }
        if (list.contains(9)) {
            System.out.println("FAIL [containsInteger]: 9 should not be present");
        }
    }

    private static void testClearInteger() {
        SortedLinkedList<Integer> list = new SortedLinkedList<>();
        list.add(10);
        list.clear();
        if (list.size() != 0 || list.iterator().hasNext()) {
            System.out.println("FAIL [clearInteger]: list not empty");
        }
    }

    private static void testIteratorInteger() {
        SortedLinkedList<Integer> list = new SortedLinkedList<>();
        list.add(3);
        list.add(1);
        list.add(2);
        List<Integer> iterated = new ArrayList<>();
        for (Integer i : list) iterated.add(i);
        if (!iterated.equals(List.of(1, 2, 3))) {
            System.out.println("FAIL [iteratorInteger]: wrong iteration order");
        }
    }

    private static void testAddString() {
        SortedLinkedList<String> list = new SortedLinkedList<>();
        list.add("banana");
        list.add("apple");
        list.add("cherry");

        List<String> expected = List.of("apple", "banana", "cherry");
        for (int i = 0; i < expected.size(); i++) {
            if (!expected.get(i).equals(list.getByIndex(i))) {
                System.out.println("FAIL [addString]: index " + i);
            }
        }
    }

    private static void testRemoveString() {
        SortedLinkedList<String> list = new SortedLinkedList<>();
        list.add("x");
        list.add("y");
        list.add("z");
        list.remove("y");
        if (list.contains("y")) {
            System.out.println("FAIL [removeString]: 'y' not removed");
        }
    }

    private static void testGetByIndexString() {
        SortedLinkedList<String> list = new SortedLinkedList<>();
        list.add("d");
        list.add("a");
        list.add("c");
        if (!list.getByIndex(0).equals("a")) {
            System.out.println("FAIL [getByIndexString]: index 0 != a");
        }
    }

    private static void testGetFirstString() {
        SortedLinkedList<String> list = new SortedLinkedList<>();
        list.add("b");
        list.add("a");
        if (!list.getFirst().equals("a")) {
            System.out.println("FAIL [getFirstString]: expected 'a'");
        }
    }

    private static void testGetLastString() {
        SortedLinkedList<String> list = new SortedLinkedList<>();
        list.add("b");
        list.add("z");
        list.add("m");
        if (!list.getLast().equals("z")) {
            System.out.println("FAIL [getLastString]: expected 'z'");
        }
    }

    private static void testContainsString() {
        SortedLinkedList<String> list = new SortedLinkedList<>();
        list.add("cat");
        list.add("dog");
        if (!list.contains("cat")) {
            System.out.println("FAIL [containsString]: 'cat' should be present");
        }
        if (list.contains("elephant")) {
            System.out.println("FAIL [containsString]: 'elephant' should not be present");
        }
    }

    private static void testClearString() {
        SortedLinkedList<String> list = new SortedLinkedList<>();
        list.add("hi");
        list.clear();
        if (list.size() != 0 || list.iterator().hasNext()) {
            System.out.println("FAIL [clearString]: list not empty after clear");
        }
    }

    private static void testIteratorString() {
        SortedLinkedList<String> list = new SortedLinkedList<>();
        list.add("c");
        list.add("a");
        list.add("b");
        List<String> iterated = new ArrayList<>();
        for (String s : list) iterated.add(s);
        if (!iterated.equals(List.of("a", "b", "c"))) {
            System.out.println("FAIL [iteratorString]: wrong order");
        }
    }

    private static void testTypeEnforcement() {
        SortedLinkedList list = new SortedLinkedList<>();
        list.add(42);
        try {
            list.add("bad");
            System.out.println("FAIL [typeEnforcement]: mixed types allowed");
        } catch (IllegalArgumentException e) {
            // do nothing. expected behavior
        }
    }
}
