package heapsort;

import org.junit.jupiter.api.Test;
import java.util.Comparator;
import static org.junit.jupiter.api.Assertions.*;

class BinaryHeapTest {

    private static HeapSort.BinaryHeap<Integer> fullHeap(Integer[] elements) {
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.naturalOrder());
        heap.heapSize = elements.length;
        return heap;
    }

    @Test
    void leftAndRight() {
        Integer[] elements = {12, 9, 8, 3, 7};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.naturalOrder());

        assertEquals(1, heap.left(0));    // fill esquerre del 12
        assertEquals(2, heap.right(0));   // fill dret del 12
        assertEquals(3, heap.left(1));    // fill esquerre del 9
        assertEquals(4, heap.right(1));   // fill dret del 9
    }
    @Test
    void parent(){
        Integer[] elements = {12, 9, 8, 3, 7};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.naturalOrder());

        assertEquals(1, heap.parent(3));
        assertEquals(1, heap.parent(4));
        assertEquals(0, heap.parent(1));
        assertEquals(0, heap.parent(2));
    }
    /*
    @Test
    void hasParent(){
        Integer[] elements = {12, 9, 8, 3, 7};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.naturalOrder());

        assertTrue(heap.hasParent(1));
        assertTrue(heap.hasParent(2));
        assertTrue(heap.hasParent(3));
        assertTrue(heap.hasParent(4));
        assertFalse(heap.hasParent(0));
    }*/

    @Test
    void hasLeft(){
        Integer[] elements = {12, 9, 8, 3, 7};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.naturalOrder());
        heap.heapSize = elements.length; //sinó al primer dona fals perquè no fica heapSize a 5 i el deixa a 0 per ser el principi i aixi 2<0, right(0) < heapSize

        assertTrue(heap.hasLeft(0));
        assertTrue(heap.hasLeft(1));
        assertFalse(heap.hasLeft(2));
        assertFalse(heap.hasLeft(3));
        assertFalse(heap.hasLeft(4));
    }

    @Test
    void hasRight(){
        Integer[] elements = {12, 9, 8, 3, 7};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.naturalOrder());
        heap.heapSize = elements.length; //sinó al primer dona fals perquè no fica heapSize a 5 i el deixa a 0 per ser el principi i aixi 2<0, right(0) < heapSize

        assertTrue(heap.hasRight(0));
        assertTrue(heap.hasRight(1));
        assertFalse(heap.hasRight(2));
        assertFalse(heap.hasRight(3));
        assertFalse(heap.hasRight(4));
    }

    @Test
    void pushedHeapSize(){
        Integer[] elements = {12, 9, 8, 3, 7};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.naturalOrder());
        heap.heapSize = elements.length - 1;

        assertTrue(heap.hasRight(0));
        assertTrue(heap.hasLeft(1));
        assertFalse(heap.hasRight(1));
    }

    @Test
    void newHeapIsEmpty() {
        var heap = new HeapSort.BinaryHeap<>(new Integer[]{12, 9, 8}, Comparator.naturalOrder());
        assertEquals(0, heap.heapSize);
        assertFalse(heap.hasLeft(0));
    }
    @Test
    void swap() {
        Integer[] elements = {1, 2, 3, 4, 5};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.naturalOrder());
        heap.swap(0, 1);
        assertArrayEquals(new Integer[]{2, 1, 3, 4, 5}, elements);
    }

    @Test
    void swapSamePosition() {
        Integer[] elements = {1, 2, 3};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.naturalOrder());
        heap.swap(1, 1);
        assertArrayEquals(new Integer[]{1, 2, 3}, elements);
    }

    @Test
    void greater() {
        var heap = fullHeap(new Integer[]{12, 9, 9});
        assertTrue(heap.greater(0, 1));
        assertFalse(heap.greater(1, 0));
        assertFalse(heap.greater(1, 2));   // iguals: no és estrictament més gran
    }

    @Test
    void greaterUsesComparator() {
        Integer[] elements = {12, 9};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.<Integer>reverseOrder());
        assertTrue(heap.greater(1, 0));    // en ordre invers, 9 "és més gran" que 12
    }

    @Test
    void biggerChild() {
        var heap = fullHeap(new Integer[]{12, 9, 8, 3, 7});
        assertEquals(1, heap.biggerChild(0));   // 9 > 8: fill esquerre
        assertEquals(4, heap.biggerChild(1));   // 7 > 3: fill dret
    }

    @Test
    void biggerChildWithOnlyLeftChild() {
        var heap = fullHeap(new Integer[]{12, 9, 8, 3, 7});
        heap.heapSize = 4;                      // el 7 ja no és al heap
        assertEquals(3, heap.biggerChild(1));
    }


    @Test
    void siftDownExampleFromStatement() {
        // Enunciat pàg. 5-7: s'ha posat l'1 (últim element) a l'arrel
        Integer[] elements = {1, 14, 10, 8, 7, 9, 3, 2, 4};
        var heap = fullHeap(elements);
        heap.siftDown(0);
        assertArrayEquals(new Integer[]{14, 8, 10, 4, 7, 9, 3, 2, 1}, elements);
    }

    @Test
    void siftDownStopsWhenNodeIsAlreadyBigger() {
        Integer[] elements = {12, 9, 8, 3, 7};
        var heap = fullHeap(elements);
        heap.siftDown(0);
        assertArrayEquals(new Integer[]{12, 9, 8, 3, 7}, elements);
    }

    @Test
    void siftDownOnLeafDoesNothing() {
        Integer[] elements = {1, 2, 3};
        var heap = fullHeap(elements);
        heap.siftDown(2);
        assertArrayEquals(new Integer[]{1, 2, 3}, elements);
    }

    @Test
    void siftDownDoesNotTouchSuffix() {
        Integer[] elements = {1, 5, 3, 9};
        var heap = fullHeap(elements);
        heap.heapSize = 3;                      // el 9 és del sufix
        heap.siftDown(0);
        assertArrayEquals(new Integer[]{5, 1, 3, 9}, elements);
    }

    @Test
    void siftDownWithEqualChildren() {
        Integer[] elements = {1, 5, 5};
        var heap = fullHeap(elements);
        heap.siftDown(0);
        // amb dos fills iguals s'agafa l'esquerre
        assertArrayEquals(new Integer[]{5, 1, 5}, elements);
    }

    @Test
    void heapifyExampleFromStatement() {
        // Enunciat pàg. 8-10
        Integer[] elements = {8, 9, 12, 3, 7};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.naturalOrder());
        heap.heapify();
        assertEquals(5, heap.heapSize);
        assertArrayEquals(new Integer[]{12, 9, 8, 3, 7}, elements);
    }

    @Test
    void heapifyEmptyArray() {
        Integer[] elements = {};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.naturalOrder());
        heap.heapify();
        assertEquals(0, heap.heapSize);
    }

    @Test
    void heapifySingleElement() {
        Integer[] elements = {42};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.naturalOrder());
        heap.heapify();
        assertEquals(1, heap.heapSize);
        assertArrayEquals(new Integer[]{42}, elements);
    }

    @Test
    void heapifyProducesValidMaxHeap() {
        Integer[] elements = {3, 1, 4, 1, 5, 9, 2, 6, 5, 3, 5};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.naturalOrder());
        heap.heapify();
        assertMaxHeap(heap);
    }


    @Test
    void moveMaxToSuffix() {
        Integer[] elements = {12, 9, 8, 3, 7};
        var heap = fullHeap(elements);
        heap.moveMaxToSuffix();
        assertEquals(4, heap.heapSize);
        assertEquals(12, (int) elements[4]);         // el màxim és al sufix
        assertMaxHeap(heap);                   // el prefix continua sent un heap
    }

    @Test
    void heapSortExampleFromStatement() {
        Integer[] elements = {8, 9, 12, 3, 7};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.naturalOrder());
        heap.heapSort();
        assertEquals(1, heap.heapSize);
        assertArrayEquals(new Integer[]{3, 7, 8, 9, 12}, elements);
    }

    private static <E> void assertMaxHeap(HeapSort.BinaryHeap<E> heap) {
        for (int i = 1; i < heap.heapSize; i++) {
            assertFalse(heap.greater(i, (i-1)/2), //hi havia heap.parent(i) i en comptes de (i-1)/2
                    "la posició " + i + " és més gran que el seu pare");
        }
    }
}



