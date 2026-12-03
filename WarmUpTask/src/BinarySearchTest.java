import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static java.util.Arrays.binarySearch;
import static org.junit.jupiter.api.Assertions.*;

class BinarySearchTest {
    BinarySearch binarySearch;
    @BeforeEach
    void setUp() {
        binarySearch = new BinarySearch();
    }
    @Test
    void testThatTargetedElementIsFound() {
        int[] array = {1, 3, 5, 6};
        int target = 5;
        int index = BinarySearch.binarySearch(array, target);
        assertEquals(2, index);

    }
    @Test
    void testThatTargetedElementIsNotFound() {
        int[] array = {1, 3, 5, 6};
        int target = 9;

        int index = BinarySearch.binarySearch(array, target);

        assertEquals(-1, index);
    }
}