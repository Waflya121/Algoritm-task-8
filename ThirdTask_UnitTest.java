import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class ThirdTask_UnitTest {

    private StringHashTable table;

    @BeforeEach
    public void setUp() {
        table = new StringHashTable();
    }

    @Test
    public void testPutAndGet() {
        table.put("apple", "red");
        assertEquals("red", table.get("apple"));
    }

    @Test
    public void testUpdateValue() {
        table.put("apple", "red");
        table.put("apple", "green");
        assertEquals("green", table.get("apple"));
        assertEquals(1, table.size());
    }

    @Test
    public void testContainsKey() {
        table.put("apple", "red");
        assertTrue(table.containsKey("apple"));
        assertFalse(table.containsKey("pear"));
    }

    @Test
    public void testRemoveFirstNode() {
        table.put("a", "1");
        table.put("b", "2");
        assertTrue(table.remove("a"));
        assertFalse(table.containsKey("a"));
        assertEquals(1, table.size());
    }

    @Test
    public void testRemoveMissing() {
        assertFalse(table.remove("missing"));
        assertEquals(0, table.size());
    }

    @Test
    public void testCollisions() {
        table.put("abc", "1");
        table.put("def", "2");
        table.put("ghi", "3");
        assertEquals("1", table.get("abc"));
        assertEquals("2", table.get("def"));
        assertEquals("3", table.get("ghi"));
    }

    @Test
    public void testResize() {
        for (int i = 0; i < 20; i++) {
            table.put("key" + i, "val" + i);
        }
        assertEquals(20, table.size());
        for (int i = 0; i < 20; i++) {
            assertEquals("val" + i, table.get("key" + i));
        }
    }

    @Test
    public void testRemoveMiddleNode() {
        table.put("x", "1");
        table.put("y", "2");
        table.put("z", "3");
        assertTrue(table.remove("y"));
        assertFalse(table.containsKey("y"));
        assertEquals("1", table.get("x"));
        assertEquals("3", table.get("z"));
    }

    @Test
    public void testGetMissing() {
        assertNull(table.get("nothing"));
    }

    @Test
    public void testSizeAfterOperations() {
        table.put("a", "1");
        table.put("b", "2");
        table.put("c", "3");
        assertEquals(3, table.size());
        table.remove("b");
        assertEquals(2, table.size());
    }
}
