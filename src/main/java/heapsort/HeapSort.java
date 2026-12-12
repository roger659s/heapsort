package heapsort;
import java.util.Comparator;
public class HeapSort<E> {
    public static <E> void sort(
            E[] elements, Comparator<? super E> cmp) {
        new BinaryHeap<>(elements, cmp).heapSort();
    }
    public static <E extends Comparable<? super E>> void sort(
            E[] elements) {
        sort(elements, Comparator.naturalOrder());
    }
    static class BinaryHeap<E> {
        final E[] elements;
        final Comparator<? super E> comparator;
        int heapSize;
        BinaryHeap(E[] elements, Comparator<? super E> comparator) {
            this.elements = elements;
            this.comparator = comparator;
            this.heapSize = 0;
        }
        void heapSort() {  }

        int left(int index){
            return 2 * index + 1;  // amb aquesta forma podem saber el index del fill esquerra
        }
        int right(int index){
            return 2 * index + 2;
        }
        int parent(int index){
            return (index - 1) / 2;
        }
        boolean hasParent(int index){
            return index != 0;
        }
        boolean hasLeft(int index){
            return left(index) < heapSize;
        }
        boolean hasRight(int index){
            return right(index) < heapSize;
        }
    }
}