
import java.util.Arrays;
//WAP in java to find the peak element in Mountain array and return its index and element itself 
class DSA15{
    public static void main(String arg[]){
        int[] arr ={2,3,4,7,5,4,2,1};
 System.out.println(Arrays.toString(arr));
        int[] sol= findMountain(arr);
        System.out.println(Arrays.toString(sol));

    }

    static int[] findMountain(int[] arr){
        int start=0;
        int end=arr.length-1;

        while(start<end){
            int mid= start +(end-start)/2;

            if(arr[mid]>arr[mid+1]){
                end=mid;
            }
            else{
                start=mid+1;
            }
          
        }
         return new int[]{start,arr[start]};
        
        
    }
}