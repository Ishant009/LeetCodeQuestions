class Solution {
    public int searchInsert(int[] nums, int target) {
        
        int j=0;
        for(int i:nums){
            if(i==target) return j;
            else if(i<target) j++;         
        }
        return j;
    }
}