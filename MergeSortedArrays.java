/**
 * Merges two sorted integer arrays into one sorted array.
 * Uses the two-pointer technique.
 *
 * Time Complexity: O(n + m)
 * Space Complexity: O(n + m)
 */
public class MergeSortedArrays {

    /**
     * Merge two sorted arrays (ascending order) into a single sorted array.
     *
     * @param arr1 first sorted array
     * @param arr2 second sorted array
     * @return merged sorted array containing all elements of arr1 and arr2
     */
    public static int[] merge(int[] arr1, int[] arr2) {
        // Lengths of the input arrays
        int n = arr1.length;
        int m = arr2.length;

        // Result array will contain all elements from both arrays
        int[] result = new int[n + m];

        // i -> current index for arr1
        // j -> current index for arr2
        // k -> current index for result
        int i = 0, j = 0, k = 0;

        // While both arrays still have elements, pick the smaller one each time
        while (i < n && j < m) {
            // If arr1's element is smaller (or equal), take it
            if (arr1[i] <= arr2[j]) {
                result[k] = arr1[i];
                i++;
            } else {
                // Otherwise take arr2's element
                result[k] = arr2[j];
                j++;
            }
            k++; // move forward in the result array
        }

        // If arr1 still has remaining elements, copy them
        while (i < n) {
            result[k] = arr1[i];
            i++;
            k++;
        }

        // If arr2 still has remaining elements, copy them
        while (j < m) {
            result[k] = arr2[j];
            j++;
            k++;
        }

        // Return the fully merged array
        return result;
    }
}
