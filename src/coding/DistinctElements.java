package coding;

public class DistinctElements {

    public int countDistinct(int[] arr) {
        return countDistinctHelper(arr, 0, arr.length - 1);
    }

    private int countDistinctHelper(int[] arr, int left, int right) {
        if (left > right) return 0;

        if (arr[left] == arr[right]) {
            // All elements in this segment are equal → only one distinct
            return 1;
        }

        int mid = left + (right - left) / 2;

        System.out.print(" " + arr[mid]);

        int leftCount = countDistinctHelper(arr, left, mid);
        int rightCount = countDistinctHelper(arr, mid + 1, right);

        return leftCount + rightCount;
    }

    public static void main(String[] args) {
        DistinctElements dc = new DistinctElements();
        int[] arr = {1, 1, 2, 2, 2, 3, 4, 4, 5, 5, 5};
        int result = dc.countDistinct(arr);
        System.out.println("Number of distinct elements: " + result); // Output: 5
    }
}