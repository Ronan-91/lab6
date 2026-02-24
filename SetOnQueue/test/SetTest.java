import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.set.Set;

/**
 * JUnit test fixture for {@code Set<String>}'s constructor and kernel methods.
 *
 * @author Angelo Blair, Jon Reed
 *
 */
public abstract class SetTest {

    /**
     * Invokes the appropriate {@code Set} constructor and returns the result.
     *
     * @return the new set
     * @ensures constructorTest = {}
     */
    protected abstract Set<String> constructorTest();

    /**
     * Invokes the appropriate {@code Set} constructor and returns the result.
     *
     * @return the new set
     * @ensures constructorRef = {}
     */
    protected abstract Set<String> constructorRef();

    /**
     * Creates and returns a {@code Set<String>} of the implementation under
     * test type with the given entries.
     *
     * @param args
     *            the entries for the set
     * @return the constructed set
     * @requires [every entry in args is unique]
     * @ensures createFromArgsTest = [entries in args]
     */
    private Set<String> createFromArgsTest(String... args) {
        Set<String> set = this.constructorTest();
        for (String s : args) {
            assert !set.contains(s) : "Violation of: every entry in args is unique";
            set.add(s);
        }
        return set;
    }

    /**
     * Creates and returns a {@code Set<String>} of the reference implementation
     * type with the given entries.
     *
     * @param args
     *            the entries for the set
     * @return the constructed set
     * @requires [every entry in args is unique]
     * @ensures createFromArgsRef = [entries in args]
     */
    private Set<String> createFromArgsRef(String... args) {
        Set<String> set = this.constructorRef();
        for (String s : args) {
            assert !set.contains(s) : "Violation of: every entry in args is unique";
            set.add(s);
        }
        return set;
    }

    // TODO - add test cases for constructor, add, remove, removeAny, contains, and size

    @Test
    public final void testConstructor() {
        Set<String> s = this.createFromArgsTest("dog", "bird", "cat");
        Set<String> sExpected = this.createFromArgsRef("dog", "bird", "cat");

        assertEquals(sExpected, s);
    }

    @Test
    public final void testAddEmpty() {
        Set<String> s = this.createFromArgsTest();
        Set<String> sExpected = this.createFromArgsRef("dog");

        s.add("dog");

        assertEquals(sExpected, s);
    }

    @Test
    public final void testAddToSet() {
        Set<String> s = this.createFromArgsTest("dog", "bird", "cat");
        Set<String> sExpected = this.createFromArgsRef("dog", "bird", "cat", "rabbit");

        s.add("rabbit");

        assertEquals(sExpected, s);
    }

    @Test
    public final void testRemoveFromSet() {
        Set<String> s = this.createFromArgsTest("dog", "bird", "cat", "rabbit");
        Set<String> sExpected = this.createFromArgsRef("dog", "bird", "cat");

        s.remove("rabbit");

        assertEquals(sExpected, s);
    }

    @Test
    public final void testRemoveToEmpty() {
        Set<String> s = this.createFromArgsTest("rabbit");
        Set<String> sExpected = this.createFromArgsRef();

        s.remove("rabbit");

        assertEquals(sExpected, s);
    }

    @Test
    public final void testRemoveAnyToEmptySet() {
        Set<String> s = this.createFromArgsTest("dog");
        Set<String> sExpected = this.createFromArgsRef("dog");

        String item = s.removeAny();
        if (sExpected.contains(item)) {
            sExpected.remove(item);
        }

        assertEquals(sExpected, s);
    }

    @Test
    public final void testRemoveAnyFromSet() {
        Set<String> s = this.createFromArgsTest("dog", "bird", "cat");
        Set<String> sExpected = this.createFromArgsRef("dog", "bird", "cat");

        String item = s.removeAny();
        if (sExpected.contains(item)) {
            sExpected.remove(item);
        }

        assertEquals(sExpected, s);
    }

    @Test
    public final void testContainsTrue() {
        Set<String> s = this.createFromArgsTest("dog", "bird", "cat", "rabbit");

        assertEquals(true, s.contains("rabbit"));
    }

    @Test
    public final void testContainsFalse() {
        Set<String> s = this.createFromArgsTest("dog", "bird", "cat", "rabbit");

        assertEquals(false, s.contains("squirrel"));
    }

    @Test
    public final void testSize5() {
        Set<String> s = this.createFromArgsTest("dog", "bird", "cat", "rabbit",
                "squirrel");

        assertEquals(5, s.size());
    }

    @Test
    public final void testSizeEmpty() {
        Set<String> s = this.createFromArgsTest();

        assertEquals(0, s.size());
    }
}
