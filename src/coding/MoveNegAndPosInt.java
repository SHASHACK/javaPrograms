package coding;


public class MoveNegAndPosInt {
    public static void main(String[] args) {
        int arr[] = {-12, 11, -13, -5, 6, -7, 5, -3, -6};
        int n = arr.length;
        int[] res = rearrange(arr, n);
        for (int i : res) {
            System.out.print(i + " ");
        }
    }

    public static int[] rearrange(int[] arr, int n) {
        int counter1 =0;
        int counter2 =n-1;
        while(counter1 <counter2) {
            if(arr[counter1] >0) {
                swap(arr, counter1,counter2);
                counter2--;
            } else if(arr[counter2] <0) {
                swap(arr, counter1,counter2);
                counter1++;
            } else {
                counter1++;
                counter2--;
            }
        }
        return arr;
    }

    private static void swap(int[] arr, int counter1, int counter2) {
        int temp = arr[counter1];
        arr[counter1] = arr[counter2];
        arr[counter2] = temp;
    }
}
