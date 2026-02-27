package practice;

public class SearchInRotatedSortedArray {
    public static void main(String[] args) {
        int arr[] = {4,5,6,7,0,1,2};
        int num = 0;
        int ind = searchInRotatedSortedArray(arr,num);
        System.out.println(ind);
    }

    private static int searchInRotatedSortedArray(int[] arr, int num) {
        int start = 0;
        int end = arr.length-1;


        while(start<=end) {
            int mid = start + (end-start)/2;
            if(num == arr[mid]) return mid;

            else if(arr[start] < arr[mid]) {
                if(num <= arr[mid] && num >= arr[start]){
                    end = mid-1;
                } else {
                    start = mid+1;
                }
            } else {
                if(num <= arr[end] && num > arr[mid]) {
                    start = mid+1;
                } else {
                    end = mid-1;
                }
            }
        }

        return -1;
    }
}
