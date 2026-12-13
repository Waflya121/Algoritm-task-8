import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SecondTask_UnitTest {

    private final RabinKarpMatcher matcher = new RabinKarpMatcher();

    @Test
    public void testExample() {
        assertEquals(2, matcher.countEvenMatches("ababa", "aba"));
    }

    @Test
    public void testOddStartIgnored() {

        assertEquals(0, matcher.countEvenMatches("babab", "aba"));
    }

    @Test
    public void testMixedParity() {
        assertEquals(3, matcher.countEvenMatches("abababa", "aba"));
    }

    @Test
    public void testNoMatch() {
        assertEquals(0, matcher.countEvenMatches("aaaaa", "bbb"));
    }

    @Test
    public void testPatternLongerThanText() {
        assertEquals(0, matcher.countEvenMatches("abc", "abcd"));
    }

    @Test
    public void testPatternEqualsText() {
        assertEquals(1, matcher.countEvenMatches("abc", "abc"));
    }

    @Test
    public void testEmptyText() {
        assertEquals(0, matcher.countEvenMatches("", "a"));
    }

    @Test
    public void testSingleCharMatches() {
        assertEquals(3, matcher.countEvenMatches("aaaaa", "a"));
    }

    @Test
    public void testMatchAtFirstPosition() {
        assertEquals(1, matcher.countEvenMatches("abcd", "ab"));
    }

    @Test
    public void testMatchAtLastEvenPosition() {
        assertEquals(1, matcher.countEvenMatches("abcabc", "abc"));
    }

    @Test
    public void testFullTextIsPattern() {
        assertEquals(1, matcher.countEvenMatches("xyz", "xyz"));
    }

    @Test
    public void testAllSameChar() {
        assertEquals(2, matcher.countEvenMatches("aaaaaa", "aaa"));
    }

    @Test
    public void testLongTextSinglePattern() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) sb.append('a');
        assertEquals(500, matcher.countEvenMatches(sb.toString(), "a"));
    }
}
