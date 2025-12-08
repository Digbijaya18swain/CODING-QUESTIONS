
import java.util.Arrays;
//return the ceiling and floor value of a number

public class DSA11{
    public static void main(String sarg[]){
        int[] arr= {12,23,25,34,45,56,66,67,89};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        int target=24;
        int ans = ceiling(arr,target);
        System.out.println(ans);

        
    }
    static int ceiling(int[] arr, int target){
        int start=0;
        int end=arr.length-1;
        //boolean isAsc= arr[start]<arr[end];
        while(start<=end){
            int mid= start+(end-start)/2;
            if(target>arr[mid]){
                start=mid+1;
            }
            else if(target<arr[mid]){
                end= mid-1;
            }
            else{
                return mid;
            }
        }
        return end;//return end for floor value

    }
} 