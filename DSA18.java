public class DSA18 {
    // WAP to find pivot element in a rotated array with duplicates
    public static void main(String arg[]){
        int[] arr = {1, 1, 2, 2, 3, 4, 1};
        System.out.println(pivotDuplicates(arr));  // Expected output: 5 (index of 4)
    }

    public static int pivotDuplicates(int[] arr){
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            // Check if mid is pivot (greater than next element)
            if (mid < end && arr[mid] > arr[mid + 1]) {
                return mid;
            }

            // Check if mid-1 is pivot (greater than mid element)
            if (mid > start && arr[mid] < arr[mid - 1]) {
                return mid - 1;
            }

            // If elements at start, mid, and end are equal, we cannot decide the side
            if (arr[start] == arr[mid] && arr[mid] == arr[end]) {
                // Check if start is pivot
                if (start < end && arr[start] > arr[start + 1]) {
                    return start;
                }
                start++;

                // Check if end-1 is pivot as end cannot be pivot
                if (end > start && arr[end - 1] > arr[end]) {
                    return end - 1;
                }
                end--;
            }
            // Left side is sorted, so pivot must be in right side
            else if (arr[start] < arr[mid] || (arr[start] == arr[mid] && arr[mid] > arr[end])) {
                start = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }

        // If no pivot found, array is not rotated, return last index as pivot
        return arr.length - 1;
    }
}
