class Solution {
    public int[] searchRange(int[] nums, int target) {
        
        int first = firstOccurance(nums, target);
        int last = lastOccurance(nums, target);
        return new int[]{first, last};
    }

    public int firstOccurance(int[] nums, int target){
        int i = 0;
        int j = nums.length-1;
        int res = -1;
        while(i<=j){
            int mid = i+(j-i)/2;
            
            if(nums[mid]<target){
                i = mid+1;
            }else if(nums[mid]==target){
                res = mid;
                j = mid-1;
            }else{
                j= mid-1;
            }
        }
        return res;
    }
    public int lastOccurance(int[] nums, int target){
        int i = 0;
        int j = nums.length-1;
        int res = -1;
        while(i<=j){
            int mid = i+(j-i)/2;
            
            if(nums[mid]<target){
                i = mid+1;
            }else if(nums[mid]==target){
                res = mid;
                i = mid+1;
            }else{
                j = mid-1;
            }
        }
        return res;
    }
}