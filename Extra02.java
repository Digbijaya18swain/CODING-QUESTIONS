import java.util.*;

public class Extra02 {
    public static void main(String arg[]){
        int[] arr={2,1,4,3,5,6,2,4,5,1,1,6,1};
       // Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        int target=1;
        int[] sol= search(arr,target);
        System.out.println(Arrays.toString(sol));

        
    }


    public static  int[] search(int[] arr, int target){

int[] ans ={-1,-1};
ans[0]=searchInd(arr,target,true);
if(ans[0]!=-1){
    ans[1]=searchInd(arr, target,false);
}
return ans;


    }
    public static int searchInd(int[] arr, int target,boolean found){
        int ans=-1;
        int start=0;
        int end= arr.length-1;

        
        while(start<=end){
            int mid= start+ (end-start)/2;
            if(target>arr[mid]){
                start= mid+1;
            }
            else if(target<arr[mid]){
                end= mid-1;
            }
            else{
                ans= mid;

                if(found){
                    end= mid-1;

                }
                else{
                    start= mid+1;
                }
            }

        }
        return ans;
    }
    
}
