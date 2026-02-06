import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for MergeSortedArrays.merge()
 */
public class MergeSortedArraysTest {

    @Test
    public void testNormalArrays() {
        int[] arr1 = {1, 3, 5};
        int[] arr2 = {2, 4, 6};

        int[] expected = {1, 2, 3, 4, 5, 6};
        int[] actual = MergeSortedArrays.merge(arr1, arr2);

        assertArrayEquals(expected, actual);
    }

    @Test
    public void testOneEmptyArray() {
        int[] arr1 = {};
        int[] arr2 = {1, 2, 3};

        int[] expected = {1, 2, 3};
        int[] actual = MergeSortedArrays.merge(arr1, arr2);

        assertArrayEquals(expected, actual);
    }

    @Test
    public void testBothEmptyArrays() {
        int[] arr1 = {};
        int[] arr2 = {};

        int[] expected = {};
        int[] actual = MergeSortedArrays.merge(arr1, arr2);

        assertArrayEquals(expected, actual);
    }

    @Test
    public void testDuplicateValues() {
        int[] arr1 = {1, 2, 2};
        int[] arr2 = {2, 3};

        int[] expected = {1, 2, 2, 2, 3};
        int[] actual = MergeSortedArrays.merge(arr1, arr2);

        assertArrayEquals(expected, actual);
    }

    @Test
    public void testNegativeNumbers() {
        int[] arr1 = {-5, -1, 2};
        int[] arr2 = {-4, 0, 3};

        int[] expected = {-5, -4, -1, 0, 2, 3};
        int[] actual = MergeSortedArrays.merge(arr1, arr2);

        assertArrayEquals(expected, actual);
    }
}
