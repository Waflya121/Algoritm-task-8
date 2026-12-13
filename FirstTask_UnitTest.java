import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class IntMinHeapTest {

    private IntMinHeap heap;

    @BeforeEach
    public void setUp() {
        heap = new IntMinHeap();
    }

    @Test
    public void testNewHeapIsEmpty() {
        assertTrue(heap.isEmpty());
        assertEquals(0, heap.size());
    }

    @Test
    public void testPeekOnEmptyThrows() {
        assertThrows(IllegalStateException.class, () -> heap.peek());
    }

    @Test
    public void testRemoveMinOnEmptyThrows() {
        assertThrows(IllegalStateException.class, () -> heap.removeMin());
    }

    @Test
    public void testAddIncreasesSize() {
        heap.add(10);
        assertEquals(1, heap.size());
        heap.add(5);
        assertEquals(2, heap.size());
        assertFalse(heap.isEmpty());
    }

    @Test
    public void testPeekReturnsMin() {
        heap.add(7);
        heap.add(2);
        heap.add(9);
        assertEquals(2, heap.peek());
        assertEquals(3, heap.size());
    }

    @Test
    public void testRemoveMinOrder() {
        heap.add(5);
        heap.add(1);
        heap.add(3);
        heap.add(2);
        heap.add(4);

        assertEquals(1, heap.removeMin());
        assertEquals(2, heap.removeMin());
        assertEquals(3, heap.removeMin());
        assertEquals(4, heap.removeMin());
        assertEquals(5, heap.removeMin());
        assertTrue(heap.isEmpty());
    }

    @Test
    public void testDuplicates() {
        heap.add(3);
        heap.add(3);
        heap.add(3);
        heap.add(1);

        assertEquals(1, heap.removeMin());
        assertEquals(3, heap.removeMin());
        assertEquals(3, heap.removeMin());
        assertEquals(3, heap.removeMin());
        assertTrue(heap.isEmpty());
    }

    @Test
    public void testGrowth() {
        int n = 1000;
        for (int i = n; i > 0; i--) {
            heap.add(i);
        }
        assertEquals(n, heap.size());
        for (int i = 1; i <= n; i++) {
            assertEquals(i, heap.removeMin());
        }
        assertTrue(heap.isEmpty());
    }

    @Test
    public void testAddAfterRemovingAll() {
        heap.add(4);
        heap.add(2);
        assertEquals(2, heap.removeMin());
        assertEquals(4, heap.removeMin());
        assertTrue(heap.isEmpty());

        heap.add(7);
        assertEquals(1, heap.size());
        assertEquals(7, heap.removeMin());
    }

    @Test
    public void testSingleElement() {
        heap.add(42);
        assertEquals(42, heap.peek());
        assertEquals(1, heap.size());
        assertEquals(42, heap.removeMin());
        assertTrue(heap.isEmpty());
    }
}
