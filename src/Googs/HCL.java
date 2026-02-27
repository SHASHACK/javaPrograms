package Googs;

public class HCL {
    public static void main(String[] args) {
        int arr[] = {2,3,4,7,8,9};
        int arr2[] = {5,6,10,11};

        int res[] = new int[arr.length+arr2.length];
        int pointer1 = 0;
        int pointer2 =0;
        int pointer3 = 0;
        while(pointer1<arr.length && pointer2<arr2.length){
            if (arr[pointer1]<arr2[pointer2]){
                res[pointer3++] = arr[pointer1++];
            }
            else {
                res[pointer3++] = arr2[pointer2++];
            }
        }

        if(pointer1 < arr.length){
            for(int i = pointer1;i<arr.length;i++){
                res[pointer3++] = arr[i];
            }
        }

        if(pointer2 < arr2.length) {
            for(int i = pointer2;i<arr2.length;i++){
                res[pointer3++] = arr2[i];
            }
        }

        for (int i : res){
            System.out.print (i + " ");
        }




        /*int key = 10;
        int ind  = checkEle(arr,key);
        System.out.println(ind);*/
    }

    /*private static int checkEle(int[] arr, int key) {
        int ind = -1;
        int left =0;
        int right = arr.length-1;
        while(left <= right){
            int mid = (right+left)/2;
            if(arr[mid] == key) return mid;
            if(key < arr[mid]) {
                right = mid-1;
            } else {
                left = mid+1;
            }
        }
        return ind;
    }*/
}
