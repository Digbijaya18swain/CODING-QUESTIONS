


public class Dsa01{
    public static void main(String arg[]){

        int[] arr ={21,23,34,56,65,78,9,0,55};
        int target=23;
        int ans= LinearSearch(arr,target);
        System.out.println(ans);
     

    }

    static int LinearSearch(int[] arr, int target){
        if(arr.length==0){
            return Integer.MIN_VALUE;
        }

        for(int index=0;index<=arr.length;index++){
            int element=arr[index];
            if(element==target){
                System.out.println("Element found");
                return index;
            }
        }
        return target;

    }
}