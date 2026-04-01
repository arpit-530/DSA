//Question :- Given an array 'arr' of size 'N'. Rotate the array from right to left 'K' times. (i.e, if K = 1, last element will come at first position,...) 


import java.util.*;

class Main {
    public static void main(String[] args) {
        // Original array
        int[] arr = {9, 8, 7, 6, 5};
        
        // Number of positions to rotate to the RIGHT
        int k = 1;

        // Call rotate function and print result
        System.out.print(Arrays.toString(rotate(arr, k)));
    }
    
    /*
     * ================== CORE CONCEPT ==================
     * 
     * RIGHT ROTATION BY k ELEMENTS:
     * --------------------------------
     * We move the last k elements to the front,
     * and shift the remaining elements to the right.
     * 
     * Example:
     * arr = [9, 8, 7, 6, 5], k = 2
     * 
     * Last k elements = [6, 5]
     * Remaining elements = [9, 8, 7]
     * 
     * Result after rotation:
     * [6, 5, 9, 8, 7]
     * 
     * --------------------------------
     * BRUTE FORCE IDEA (NOT USED HERE):
     * - Take last k elements into temp array
     * - Shift remaining elements right
     * - Place temp elements at beginning
     * Time: O(n), Space: O(k)
     * 
     * --------------------------------
     * OPTIMIZED APPROACH (USED HERE):
     * REVERSAL ALGORITHM
     * 
     * Key idea:
     * Instead of moving elements manually,
     * we rearrange them using reversals.
     * 
     * Steps:
     * 1. Reverse entire array
     * 2. Reverse first k elements
     * 3. Reverse remaining elements
     * 
     * This gives correct rotated order in O(n) time and O(1) space.
     */
    
    public static int[] rotate(int[] arr, int k){
        
        // Handle cases where k is greater than array size
        // Example: k = 6, n = 5 → same as k = 1
        k = k % arr.length;

        /*
         * WHY REVERSAL WORKS:
         * 
         * Original:
         * [A B C D E]
         * Suppose k = 2 → want:
         * [D E A B C]
         * 
         * STEP 1: Reverse whole array
         * [E D C B A]
         * 
         * STEP 2: Reverse first k elements (first 2)
         * [D E C B A]
         * 
         * STEP 3: Reverse remaining elements
         * [D E A B C]  ← final answer
         */

        // STEP 1: Reverse entire array
        arr = reverse(arr, 0, arr.length - 1);

        // STEP 2: Reverse first k elements
        arr = reverse(arr, 0, k - 1);

        // STEP 3: Reverse remaining elements
        arr = reverse(arr, k, arr.length - 1);

        return arr;
    }
    
    /*
     * REVERSE FUNCTION:
     * -----------------
     * Reverses elements between index i and j (inclusive)
     * 
     * LOGIC:
     * - Swap first and last elements
     * - Move inward
     * - Repeat until pointers meet
     * 
     * Example:
     * arr = [1, 2, 3, 4, 5], i = 0, j = 4
     * → [5, 4, 3, 2, 1]
     */
    public static int[] reverse(int[] arr, int i, int j){
        int temp = 0;

        while(j > i){
            // Swap arr[i] and arr[j]
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;

            // Move pointers toward center
            i++;
            j--;
        }

        return arr;
    }
}