class Solution {
    public int findPeakElement(int[] nums) {
        
        int i = 0;
        int j = nums.length-1;
        int res = 0;
        while(i<=j){
            int mid = (i+j)/2;
            System.out.println(mid);
            if(mid!=nums.length-1 && nums[mid]<nums[mid+1]) i = mid+1;
            else{
                res = mid;
                j = mid-1;
            }
        }
        return res;
    }
}