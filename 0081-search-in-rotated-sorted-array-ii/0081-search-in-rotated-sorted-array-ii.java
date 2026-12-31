class Solution {
    public boolean search(int[] nums, int target) {
        
        int i = 0;
        int j = nums.length-1;
        Arrays.sort(nums);
        while(i<=j){
            int mid = (i+j)/2;
            if(nums[mid]==target){
                return true;
            }else if(nums[mid]<target){
                i = mid+1;
            }else{
                j = mid-1;
            }
            System.out.println(mid);
            // while(i<nums.length-1 && nums[i]==nums[i+1]){
            //     i++;
            // }
            // while(j>0 && nums[j]==nums[j-1]){
            //     j--;
            // }
            
        }
        return false;
    }
}