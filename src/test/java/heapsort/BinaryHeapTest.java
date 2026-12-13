package heapsort;

import org.junit.jupiter.api.Test;
import java.util.Comparator;
import static org.junit.jupiter.api.Assertions.*;

class BinaryHeapTest {

    //@Test
    //void swap() {
        //Integer[] elements = {1, 2, 3, 4, 5};
        //var heap = new HeapSort.BinaryHeap<>(
                //elements,
                //Comparator.naturalOrder());
        //heap.swap(0, 1);
        //Integer[] expected = {2, 1, 3, 4, 5};
        //assertArrayEquals(expected, elements);
    //}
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

    @Test
    void hasParent(){
        Integer[] elements = {12, 9, 8, 3, 7};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.naturalOrder());

        assertTrue(heap.hasParent(1));
        assertTrue(heap.hasParent(2));
        assertTrue(heap.hasParent(3));
        assertTrue(heap.hasParent(4));
        assertFalse(heap.hasParent(0));
    }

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

        assertTrue(heap.hasLeft(1));
        assertFalse(heap.hasRight(1));
    }
}
