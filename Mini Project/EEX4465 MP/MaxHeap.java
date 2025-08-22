import java.util.ArrayList;

public class MaxHeap {
    private ArrayList<Event> heap;

    public MaxHeap() {
        heap = new ArrayList<>();
    }

    private int parent(int i) { return (i - 1) / 2; }
    private int left(int i) { return 2 * i + 1; }
    private int right(int i) { return 2 * i + 2; }

    public void insert(Event event) {
        heap.add(event);
        heapifyUp(heap.size() - 1);
    }

    private void heapifyUp(int i) {
        while (i > 0 && heap.get(parent(i)).compareTo(heap.get(i)) < 0) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    public Event extractMax() {
        if (heap.size() == 0) return null;
        if (heap.size() == 1) return heap.remove(0);

        Event max = heap.get(0);
        heap.set(0, heap.remove(heap.size() - 1));
        heapifyDown(0);
        return max;
    }

    private void heapifyDown(int i) {
        int largest = i;
        int left = left(i);
        int right = right(i);

        if (left < heap.size() && heap.get(left).compareTo(heap.get(largest)) > 0) {
            largest = left;
        }

        if (right < heap.size() && heap.get(right).compareTo(heap.get(largest)) > 0) {
            largest = right;
        }

        if (largest != i) {
            swap(i, largest);
            heapifyDown(largest);
        }
    }

    private void swap(int i, int j) {
        Event temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public void display() {
        for (Event e : heap) {
            System.out.println(e);
        }
    }
}
