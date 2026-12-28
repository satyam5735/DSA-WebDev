package bsts301p;

public class BlockSwap {
    public static void leftRotate(int[] arr, int d){
        int n = arr.length;
        d %= n;
        blockSwap(arr,0,d,n);
    }
    static void blockSwap(int[] arr,int start1,int start2,int size){
        for(int i=0; i<size; i++){
            int temp = arr[start1+i];
            arr[start1+i] = arr[start2+i];
            arr[start2+i] = temp;
        }
    }
}
