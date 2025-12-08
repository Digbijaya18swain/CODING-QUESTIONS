public class DSA19 {
    //WAP to count the number of rotations in an array
    public static void main(String ar[]){
int[] arr={18,15,12,3,6,8,9,10};
System.out.println(countrotation(arr));

    }

    /*public static int countrotation(int[] arr){
        int start=0;
        int end= arr.length-1;
        int count=0;

        for(int i=0;i<=arr.length-1;i++){
            if(arr[end]<arr[i]){
                count++;
            }
        }
        return count;
        

    }*/
    public static int countrotation(int[] arr){

        int start=0;
        int end=arr.length-1;

        while(start<end){
            if(arr[start]<=arr[end]){
                return start;
            }

            int mid=start +(end-start)/2;
if(arr[mid]<arr[mid+1]&& arr[mid]<arr[mid-1]){
    return mid;
}
else if(arr[mid]>=arr[start]){
    start=mid+1;
}
else if(arr[mid]<=arr[end]){
    end=mid-1;
    
}

        }
        return Integer.MAX_VALUE;

    }

    
}
