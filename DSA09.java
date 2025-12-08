import java.util.*;


class DSA09{
    public static void main(String arg[]){


        int[] arr={-12,13,-1,45,2,12,34,1,67,99,0,8,-11};
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        int target= 8;
        int ans = binary(arr,target);
        System.out.println(ans);
        
    }

static int binary(int[] arr, int target){
    int start =0;
    int end= arr.length-1;



    while(start<=end){
        int mid= start +(end-start)/2;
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





