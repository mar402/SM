import org.example.SortedLinkedList;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.*;

public class SortedLinkedListTest {

    @Test
    public void stringSortedLinkedListTest_add() {
        // create test values (unsorted)
        String[] arr = createStringTestValues();
        print(arr);

        // create sorted linked list from unsorted test values
        SortedLinkedList<String> stringList = SortedLinkedList.createStringSortedLinkedList();
        for (String str : arr) {
            stringList.add(str);
        }
        stringList.print();

        // sort test values and compare to sorted linked list values
        Arrays.sort(arr);
        print(arr);
        int i = 0;
        Iterator<String> iterator = stringList.iterator();
        while (iterator.hasNext()) {
            Assertions.assertEquals(arr[i++], iterator.next());
        }
        Assertions.assertEquals(arr.length, i);
    }

    @Test
    public void stringSortedLinkedListTest_remove() {
        // create test values (unsorted)
        String[] arr = createStringTestValues();
        print(arr);

        // create sorted linked list from unsorted test values
        SortedLinkedList<String> stringList = SortedLinkedList.createStringSortedLinkedList();
        for (String str : arr) {
            stringList.add(str);
        }
        stringList.print();

        // sort test values
        Arrays.sort(arr);
        print(arr);

        // remove value from sorted linked list
        int k = stringList.indexOf("59");
        System.out.println("Index of \"59\" is " + k);
        stringList.remove("59");
        stringList.print();
        // do comparison
        int i = 0;
        Iterator<String> iterator = stringList.iterator();
        while (iterator.hasNext()) {
            Assertions.assertEquals(arr[i++], iterator.next());
            // skip kth element ("59") while iterating over the sorted test values as it has been removed from sorted linked list
            if (i == k) i++;
        }
        // sorted linked list must be now one element shorter
        Assertions.assertEquals(arr.length - 1, stringList.size());
    }

    private String[] createStringTestValues() {
        String[] arr = new String[] {"Zz", "ABC", "pqr", "ha", "xch", "59", "1a", "ZZZ", "gtl", "1"};
        return arr;
    }

    private void print(String[] arr) {
        Arrays.stream(arr).map(s -> s + " ").forEach(System.out::print);
        System.out.println();
    }

    @Test
    public void intSortedLinkedListTest_add() {
        // create test values (unsorted)
        int[] arr = createIntTestValues();
        print(arr);

        // create sorted linked list from unsorted test values
        SortedLinkedList<Integer> intList = SortedLinkedList.createIntSortedLinkedList();
        for (int i : arr) {
            intList.add(i);
        }
        intList.print();

        // sort test values and compare to sorted linked list values
        Arrays.sort(arr);
        print(arr);
        int i = 0;
        Iterator<Integer> iterator = intList.iterator();
        while (iterator.hasNext()) {
            Assertions.assertEquals(arr[i++], iterator.next());
        }
        Assertions.assertEquals(arr.length, i);
    }

    @Test
    public void intSortedLinkedListTest_remove() {
        // create test values (unsorted)
        int[] arr = createIntTestValues();
        print(arr);

        // create sorted linked list from unsorted test values
        SortedLinkedList<Integer> intList = SortedLinkedList.createIntSortedLinkedList();
        for (int i : arr) {
            intList.add(i);
        }
        intList.print();

        // sort test values
        Arrays.sort(arr);
        print(arr);

        // remove 10th value from sorted linked list
        System.out.println("10th value is " + arr[10]);
        intList.remove(arr[10]);
        intList.print();
        // do comparison
        int i = 0;
        Iterator<Integer> iterator = intList.iterator();
        while (iterator.hasNext()) {
            Assertions.assertEquals(arr[i++], iterator.next());
            // skip 10th element while iterating over the sorted test values
            if (i == 10) i++;
        }
        // sorted linked list must be now one element shorter
        Assertions.assertEquals(arr.length - 1, intList.size());
    }

    private int[] createIntTestValues() {
        int[] arr = new int[20];
        Random r = new Random();
        for (int i = 0; i < 20; i++) {
            arr[i] = r.nextInt();
        }
        return arr;
    }

    private void print(int[] arr) {
        Arrays.stream(arr).mapToObj(i -> i).map(i -> i + " ").forEach(System.out::print);
        System.out.println();
    }

}
