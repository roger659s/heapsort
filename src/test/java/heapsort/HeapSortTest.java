package heapsort;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class HeapSortTest {

    @Test
    void emptyArray() {
        Integer[] elements = {};
        HeapSort.sort(elements);
        assertArrayEquals(new Integer[]{}, elements);
    }

    @Test
    void singleElement() {
        Integer[] elements = {7};
        HeapSort.sort(elements);
        assertArrayEquals(new Integer[]{7}, elements);
    }

    @Test
    void twoElements() {
        Integer[] elements = {2, 1};
        HeapSort.sort(elements);
        assertArrayEquals(new Integer[]{1, 2}, elements);
    }

    @Test
    void exampleFromStatement() {
        Integer[] elements = {8, 9, 12, 3, 7};
        HeapSort.sort(elements);
        assertArrayEquals(new Integer[]{3, 7, 8, 9, 12}, elements);
    }

    @Test
    void alreadySorted() {
        Integer[] elements = {1, 2, 3, 4, 5, 6};
        HeapSort.sort(elements);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5, 6}, elements);
    }

    @Test
    void reverseSorted() {
        Integer[] elements = {6, 5, 4, 3, 2, 1};
        HeapSort.sort(elements);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5, 6}, elements);
    }

    @Test
    void withDuplicates() {
        Integer[] elements = {3, 1, 3, 2, 1, 3};
        HeapSort.sort(elements);
        assertArrayEquals(new Integer[]{1, 1, 2, 3, 3, 3}, elements);
    }

    @Test
    void allEqual() {
        Integer[] elements = {4, 4, 4, 4};
        HeapSort.sort(elements);
        assertArrayEquals(new Integer[]{4, 4, 4, 4}, elements);
    }

    @Test
    void negativeNumbers() {
        Integer[] elements = {0, -5, 3, -1, -5};
        HeapSort.sort(elements);
        assertArrayEquals(new Integer[]{-5, -5, -1, 0, 3}, elements);
    }

    @Test
    void strings() {
        String[] elements = {"Maria", "Hugo", "Peter", "Bella", "Josh", "Lucy"};
        HeapSort.sort(elements);
        assertArrayEquals(new String[]{"Bella", "Hugo", "Josh", "Lucy", "Maria", "Peter"}, elements);
    }

    @Test
    void customComparatorReverseOrder() {
        Integer[] elements = {8, 9, 12, 3, 7};
        HeapSort.sort(elements, Comparator.reverseOrder());
        assertArrayEquals(new Integer[]{12, 9, 8, 7, 3}, elements);
    }

    @Test
    void customComparatorByLength() {
        String[] elements = {"ccc", "a", "dddd", "bb"};
        HeapSort.sort(elements, Comparator.comparingInt(String::length));
        assertArrayEquals(new String[]{"a", "bb", "ccc", "dddd"}, elements);
    }

    @Test
    void randomArraysMatchArraysSort() {
        Random random = new Random(42);
        for (int n = 0; n <= 200; n++) {
            Integer[] elements = new Integer[n];
            for (int i = 0; i < n; i++) {
                elements[i] = random.nextInt(50);
            }
            Integer[] expected = elements.clone();
            Arrays.sort(expected);
            HeapSort.sort(elements);
            assertArrayEquals(expected, elements, "falla amb n = " + n);
        }
    }
}
