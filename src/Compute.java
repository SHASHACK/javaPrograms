public class Compute {
    public static void main(String[] args) {
        int n = 15;
        int x = search(n);
        System.out.println(x);
        int  currEle = 1;
        for(int i =1;i<=x;i++){
            for(int j =1;j<= x-i;j++){
                System.out.print(" ");
            }
            for(int j =1;j<= i;j++){
                System.out.print(currEle++ +" ");
            }
            System.out.println();
        }
    }

    private static int search(int n) {
        int left = 0;
        int right = n;
        int mid =0;
        while(left <= right){
            mid = (left+right)/2;
            if( mid*(mid+1)/2 == n)
                return mid;
            else if( mid*(mid+1)/2 >n)
                right = mid-1;
            else
                left =  mid+1;
            }
            return  mid;

        }
}
