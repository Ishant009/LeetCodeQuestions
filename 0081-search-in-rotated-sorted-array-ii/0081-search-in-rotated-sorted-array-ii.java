class Solution {
    public boolean search(int[] nums, int target) {
        
        int i = 0;
        int j = nums.length-1;
        Arrays.sort(nums);
        while(i<=j){
            int mid = (i+j)/2;
            if(nums[mid]==target){
                return true;
            }
            if(target>nums[j]){
                if(nums[i]<= target && nums[mid]>target){
                    j=j-1;
                }else{
                    i = i+1;
                }
            }else{
                if(nums[j]>=target && nums[mid]<target){
                    i= mid+1;
                }else{
                    j = j-1;
                }
            }
            
        }
        return false;
    }
}