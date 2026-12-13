package heapsort;
import java.util.Comparator;
public class HeapSort {
    public static <E> void sort(
            E[] elements, Comparator<? super E> cmp) {
        if (elements == null || elements.length <= 1) {
            return;
        }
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
        void heapSort() {
            heapify();
            while (heapSize > 1) {
                moveMaxToSuffix();
            }
        }

        void moveMaxToSuffix() {
            heapSize--;
            swap(0, heapSize);
            siftDown(0);
        }

        void heapify() {
            heapSize = elements.length;
            for (int i = parent(heapSize - 1); i >= 0; i--) {
                siftDown(i);
            }
        }

        void siftDown(int index) {
            int current = index;
            while (hasLeft(current)) {
                int child = biggerChild(current);
                if (!greater(child, current)) {
                    return;     // ja és més gran o igual que els fills: fet
                }
                swap(current, child);
                current = child;
            }
        }

        int biggerChild(int index) {
            int biggerIndex = left(index);
            if (hasRight(index) && greater(right(index), biggerIndex)) {
                biggerIndex = right(index);
            }
            return biggerIndex;
        }

        boolean greater(int i, int j) {
            return comparator.compare(elements[i], elements[j]) > 0;
        }

        void swap(int i, int j) {
            E tmp = elements[i];
            elements[i] = elements[j];
            elements[j] = tmp;
        }


        int left(int index){
            return 2 * index + 1;
        }
        int right(int index){
            return 2 * index + 2;
        }
        int parent(int index){
            return (index - 1) / 2;
        }
        /*boolean hasParent(int index){
            return index != 0;
        } No cal usar-se finalment
         */
        boolean hasLeft(int index){
            return left(index) < heapSize;
        }
        boolean hasRight(int index){
            return right(index) < heapSize;
        }
    }
}