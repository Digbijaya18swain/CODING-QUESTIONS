public class DSA16 {
    //WAP TO FIND ELEMENT IN MOUNTAIN ARRAY
    public static void main(String arg[]){
        int[] arr= {2,3,4,7,9,11,13,10,8,6,1};
        int target=1;
        int sol= findinMountain(arr, target);
        System.out.println(sol);
    }
    

    static int peakelement(int[] arr){
        int start=0;
        int end=arr.length-1;

        while(start<end){
            int mid=start+(end-start)/2;
            if(arr[mid]>arr[mid+1]){
                end=mid;

            }
            else{
                start=mid+1;
            }

        }
        return start;
    }
    static int binarysearch(int[] arr,int target,int start,int end){
        boolean isAsc= arr[start]<arr[end];
        while(start<=end){
             int mid=start+(end-start)/2;
             if(isAsc){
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
                else{
                    if(target>arr[mid]){
                   end=mid-1 ;
                }
                else if(target<arr[mid]){
                    start=mid+1;
                }
                else{
                    return mid;
                }
                
             }

        }
        return Integer.MIN_VALUE;
    }

    static int findinMountain(int[] arr,int target){
        int peak= peakelement(arr);
        int firsttry= binarysearch( arr, target,0,peak);
        if(firsttry != Integer.MIN_VALUE){
            return firsttry;
        }
        else{
            return binarysearch(arr,target,peak+1,arr.length-1);
        }
    }


    
}
