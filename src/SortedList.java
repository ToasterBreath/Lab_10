import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class SortedList implements Iterable<String> {

    private final ArrayList<String> elements;

    public SortedList() {
        this.elements = new ArrayList<>();
    }

    public SortedList(int initialCapacity) {
        this.elements = new ArrayList<>(initialCapacity);
    }

    public int binarySearch(String target) {
        if (target == null) {
            throw new IllegalArgumentException("Target cannot be null");
        }

        int low = 0;
        int high = elements.size() - 1;

        while (low <= high) {
            int mid = (low + high) >>> 1;
            String midVal = elements.get(mid);
            int cmp = midVal.compareTo(target);

            if (cmp < 0) {
                low = mid + 1;
            } else if (cmp > 0) {
                high = mid - 1;
            } else {
                return mid; // Key found
            }
        }
        return -(low + 1); // Key not found
    }

    public boolean add(String element) {
        insert(element);
        return true;
    }

    public int insert(String element) {
        if (element == null) {
            throw new IllegalArgumentException("Element cannot be null");
        }

        int index = binarySearch(element);
        int insertIndex;

        if (index >= 0) {
            // If already present, insert at the found index
            insertIndex = index;
        } else {
            // If not found, index is (-(insertion point) - 1)
            insertIndex = -(index + 1);
        }

        elements.add(insertIndex, element);
        return insertIndex;
    }

    public static class SearchResult {
        private final boolean found;
        private final int index;
        private final String target;

        public SearchResult(boolean found, int index, String target) {
            this.found = found;
            this.index = index;
            this.target = target;
        }

        public boolean isFound() {
            return found;
        }

        public int getIndex() {
            return index;
        }

        public String getTarget() {
            return target;
        }

        @Override
        public String toString() {
            if (found) {
                return "Found \"" + target + "\" at index " + index;
            } else {
                return "\"" + target + "\" not found. Location where it would be: index " + index;
            }
        }
    }

    public SearchResult search(String target) {
        if (target == null) {
            throw new IllegalArgumentException("Target cannot be null");
        }

        int result = binarySearch(target);
        if (result >= 0) {
            return new SearchResult(true, result, target);
        } else {
            int insertionPoint = -(result + 1);
            return new SearchResult(false, insertionPoint, target);
        }
    }

    public String get(int index) {
        return elements.get(index);
    }

    public String remove(int index) {
        return elements.remove(index);
    }

    public boolean remove(String element) {
        if (element == null) return false;
        int idx = binarySearch(element);
        if (idx >= 0) {
            elements.remove(idx);
            return true;
        }
        return false;
    }

    public int size() {
        return elements.size();
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    public void clear() {
        elements.clear();
    }

    public boolean contains(String target) {
        if (target == null) return false;
        return binarySearch(target) >= 0;
    }

    public int indexOf(String target) {
        if (target == null) return -1;
        int result = binarySearch(target);
        return result >= 0 ? result : -1;
    }

    public List<String> toList() {
        return Collections.unmodifiableList(elements);
    }

    @Override
    public Iterator<String> iterator() {
        return elements.iterator();
    }

    @Override
    public String toString() {
        return elements.toString();
    }
}
