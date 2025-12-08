
import java.util.Arrays;

public class DSA14 {
    public static void main(String arg[]){
        int[] arr= {1,2,3,4,5,6,7,8,9,10,23,45,67,87,65,44,332,11,22,33,44,55,66,77,88,89,99,98,987,543,213,456,654,987,998};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        int target= 543;
        int sol= give_range(arr, target);
        System.out.println(sol);
    }

    static int give_range(int[] arr,int target){
        int start=0;
        int end=2;
        while(end<arr.length && target>arr[end]){
            int newStart= end+1;
            end= end+(end-start +1)*2;
            start= newStart;
        }
        return iterate(arr, target, start, end);
    }

    static int iterate(int[] arr,int target,int start,int end){
        while(start<=end){
            int mid= start+(end-start)/2;
            if(target>arr[mid]){
                start=mid+1;
            }
            else if(target<arr[mid]){
                end=mid-1;
            }
            else{
                return mid;
            }
        }
        return Integer.MAX_VALUE;

    }
    
}
