import java.util.Scanner;

class IntMinHeap {
    private int[] heap;
    private int size;
    private int capacity;

    public IntMinHeap() {
        capacity = 10;
        heap = new int[capacity];
        size = 0;
    }

    public IntMinHeap(int startCapacity) {
        capacity = Math.max(1, startCapacity);
        heap = new int[capacity];
        size = 0;
    }

    public void add(int value) {
        if (size == capacity) {
            grow();
        }
        heap[size] = value;
        siftUp(size);
        size++;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        return heap[0];
    }

    public int removeMin() {
        if (isEmpty()) {
            throw new IllegalStateException("Heap is empty");
        }
        int min = heap[0];
        size--;
        heap[0] = heap[size];
        if (size > 0) {
            siftDown(0);
        }
        return min;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void siftUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap[i] < heap[parent]) {
                swap(i, parent);
                i = parent;
            } else {
                break;
            }
        }
    }

    private void siftDown(int i) {
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;

            if (left < size && heap[left] < heap[smallest]) smallest = left;
            if (right < size && heap[right] < heap[smallest]) smallest = right;

            if (smallest == i) break;

            swap(i, smallest);
            i = smallest;
        }
    }

    private void swap(int i, int j) {
        int tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
    }

    private void grow() {
        capacity *= 2;
        int[] newHeap = new int[capacity];
        for (int i = 0; i < size; i++) {
            newHeap[i] = heap[i];
        }
        heap = newHeap;
    }
}

public class FirstTask {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        IntMinHeap heap = new IntMinHeap(n + 1);
        for (int i = 0; i < n; i++) {
            heap.add(sc.nextInt());
        }

        if (k > n) k = n;

        long sum = 0;
        for (int i = 0; i < k; i++) {
            sum += heap.removeMin();
        }

        System.out.println(sum);
        sc.close();
    }
}
