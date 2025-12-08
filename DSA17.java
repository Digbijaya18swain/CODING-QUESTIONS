class DSA17{
    //WAP to extract pivot eleemnt in a rotated numsay and finf=d the targeted element 
    public static void main(String arg[]){

        int[] nums = {6,7,8,1,2,3,4,5};
        int target=4;
        int sol= searching (nums, target);
        
        System.out.println(" pivot element is" +pivotele(nums));
        System.out.println(sol);
    }
    static int pivotele(int[] nums){
        int start=0;
        int end=nums.length-1;

        while(start<=end){
            int mid= start + (end-start)/2;

            if(mid>start && nums[mid]<nums[mid-1]){
             return mid-1;
            }
            else if(mid<end && nums[mid]>nums[mid+1]){
                return mid;

            }
            else if(nums[mid]<= nums[start]){
                end=mid-1;

            }
            else if(nums[mid]>nums[start]){
                start= mid+1;
            }
        }
        return Integer.MIN_VALUE;
    }

    static int binary(int[] nums,int target,int start,int end){
        while(start<=end){
            int mid= start+ (end-start)/2;
            if(target>nums[mid]){
                start= mid+1;
            }
            else if(target<nums[mid]){
                end= mid-1;
            }
            else{
                return mid;
            }
        }
        return Integer.MIN_VALUE;
    }

    static int searching(int[] nums,int target){
        int pivot= pivotele (nums);
        if(pivot == Integer.MIN_VALUE){
            return binary (nums, target,0, nums.length-1);
        }

        if (nums[pivot]==target){
            return pivot;
        }
        else if(target> nums[0]){
            return binary (nums,target,0,pivot-1);
        }
        else{
            return binary (nums,target,pivot+1, nums.length-1);
        }
        

    }
}