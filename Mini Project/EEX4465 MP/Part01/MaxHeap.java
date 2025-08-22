public class MaxHeap {
    private Event[] heap;
    private int size;
    private int capacity;

    public MaxHeap(int capacity) {
        this.capacity = capacity;
        this.heap = new Event[capacity];
        this.size = 0;
    }

    private int getParent(int index) { return (index - 1) / 2; }
    private int getLeftChild(int index) { return 2 * index + 1; }
    private int getRightChild(int index) { return 2 * index + 2; }

    private void swap(int i, int j) {
        Event temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    public void insert(Event event) {
        if (size == capacity) {
            System.out.println("Heap is full.");
            return;
        }

        heap[size] = event;
        int current = size;

        while (current > 0 && heap[current].getPriorityValue() > heap[getParent(current)].getPriorityValue()) {
            swap(current, getParent(current));
            current = getParent(current);
        }

        size++;
    }

    public Event extractMax() {
        if (size == 0) {
            System.out.println("Heap is empty.");
            return null;
        }

        Event max = heap[0];
        heap[0] = heap[size - 1];
        size--;

        heapifyDown(0);
        return max;
    }

    private void heapifyDown(int index) {
        int largest = index;
        int left = getLeftChild(index);
        int right = getRightChild(index);

        if (left < size && heap[left].getPriorityValue() > heap[largest].getPriorityValue()) {
            largest = left;
        }

        if (right < size && heap[right].getPriorityValue() > heap[largest].getPriorityValue()) {
            largest = right;
        }

        if (largest != index) {
            swap(index, largest);
            heapifyDown(largest);
        }
    }

    public void printHeap() {
        for (int i = 0; i < size; i++) {
            System.out.println(heap[i]);
        }
    }
}
