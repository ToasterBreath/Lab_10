public class SortedListTest {

    public static void main(String[] args) {
        testAddAndOrder();
        testDuplicates();
        testBinarySearchFound();
        testBinarySearchNotFound();
        testSearchResultObject();
        testEdgeCases();
        System.out.println("ALL SORTED LIST TESTS PASSED SUCCESSFULLY!");
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (expected == null && actual == null) return;
        if (expected != null && expected.equals(actual)) return;
        throw new AssertionError("FAIL: " + message + " | Expected: " + expected + ", Actual: " + actual);
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("FAIL: " + message);
        }
    }

    private static void testAddAndOrder() {
        SortedList list = new SortedList();
        list.add("Zebra");
        list.add("Apple");
        list.add("Mango");
        list.add("Banana");
        list.add("Cherry");

        assertEquals(5, list.size(), "Size after adding 5 elements");
        assertEquals("Apple", list.get(0), "Index 0");
        assertEquals("Banana", list.get(1), "Index 1");
        assertEquals("Cherry", list.get(2), "Index 2");
        assertEquals("Mango", list.get(3), "Index 3");
        assertEquals("Zebra", list.get(4), "Index 4");
    }

    private static void testDuplicates() {
        SortedList list = new SortedList();
        list.add("Banana");
        list.add("Apple");
        list.add("Banana");

        assertEquals(3, list.size(), "Size after adding duplicates");
        assertEquals("Apple", list.get(0), "Index 0");
        assertEquals("Banana", list.get(1), "Index 1");
        assertEquals("Banana", list.get(2), "Index 2");
    }

    private static void testBinarySearchFound() {
        SortedList list = new SortedList();
        list.add("Banana");
        list.add("Apple");
        list.add("Date");
        list.add("Cherry");

        // List is: Apple(0), Banana(1), Cherry(2), Date(3)
        assertEquals(0, list.binarySearch("Apple"), "Search Apple");
        assertEquals(1, list.binarySearch("Banana"), "Search Banana");
        assertEquals(2, list.binarySearch("Cherry"), "Search Cherry");
        assertEquals(3, list.binarySearch("Date"), "Search Date");
    }

    private static void testBinarySearchNotFound() {
        SortedList list = new SortedList();
        list.add("Banana");
        list.add("Date");

        // List is: Banana(0), Date(1)
        // "Apple" -> insertion point 0 -> returns -(0 + 1) = -1
        assertEquals(-1, list.binarySearch("Apple"), "Search Apple (before all)");

        // "Cherry" -> insertion point 1 -> returns -(1 + 1) = -2
        assertEquals(-2, list.binarySearch("Cherry"), "Search Cherry (between Banana and Date)");

        // "Fig" -> insertion point 2 -> returns -(2 + 1) = -3
        assertEquals(-3, list.binarySearch("Fig"), "Search Fig (after all)");
    }

    private static void testSearchResultObject() {
        SortedList list = new SortedList();
        list.add("Dog");
        list.add("Cat");
        list.add("Elephant");

        // List: Cat(0), Dog(1), Elephant(2)
        SortedList.SearchResult foundRes = list.search("Dog");
        assertTrue(foundRes.isFound(), "Dog should be found");
        assertEquals(1, foundRes.getIndex(), "Dog index");
        assertEquals("Dog", foundRes.getTarget(), "Dog target");

        SortedList.SearchResult notFoundRes = list.search("Bear");
        assertTrue(!notFoundRes.isFound(), "Bear should not be found");
        assertEquals(0, notFoundRes.getIndex(), "Bear insertion location");
        assertEquals("Bear", notFoundRes.getTarget(), "Bear target");

        SortedList.SearchResult notFoundRes2 = list.search("Fox");
        assertTrue(!notFoundRes2.isFound(), "Fox should not be found");
        assertEquals(3, notFoundRes2.getIndex(), "Fox insertion location");
    }

    private static void testEdgeCases() {
        SortedList list = new SortedList();
        assertEquals(0, list.size(), "Initial size");
        assertTrue(list.isEmpty(), "Initial isEmpty");
        assertEquals(-1, list.binarySearch("Anything"), "Search empty list");

        list.add("");
        list.add(" ");
        list.add("a");
        list.add("A");

        // In ASCII: "" < " " < "A" < "a"
        assertEquals(4, list.size(), "Size after special strings");
        assertEquals("", list.get(0), "Empty string first");
        assertEquals(" ", list.get(1), "Space string second");
        assertEquals("A", list.get(2), "Uppercase A third");
        assertEquals("a", list.get(3), "Lowercase a fourth");
    }
}
