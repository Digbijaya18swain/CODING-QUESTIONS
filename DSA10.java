import java.util.Arrays;
public class DSA10 {
    public static void main(String arg[]){


        int[] arr={1,2,3,0,4,5,6,7,8,9};
       // String str="Hello there My name is Khan";
        int target=5;
         Arrays.sort(arr);
         
        int ans=acousticBinary(arr, target);
    
        System.out.println(Arrays.toString(arr));

        System.out.println(ans);
        
}

static int acousticBinary(int[] arr, int target){

    int start=0;
    int end= arr.length-1;
    
    
    boolean isAsc= arr[start]<arr[end];
while(start<=end){
    int mid= start +(end-start)/2;

    if(isAsc){
        if(target<arr[mid]){
            end= mid-1;

        }
        else if(target>arr[mid]){
            start=mid+1;
        }
        else{
            return mid;
        }
    }
        else{
         if(target>arr[mid]){
            start= mid+1;

        }
        else if(target<arr[mid]){
            end=mid-1;
        }
        else{
            return mid;
        }
    }
    
    }
    return Integer.MAX_VALUE;
}
    
}
