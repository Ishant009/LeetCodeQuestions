class Solution {
    public int findMin(int[] nums) {
        int i=0;
        int j=nums.length-1;
        int res = Integer.MAX_VALUE;
        while(i<=j){
            int mid = (i+j)/2;
            
            if(nums[mid]>nums[j]){
                i = mid+1;
            }else{
                res = Math.min(res, nums[mid]);
                // System.out.println(res +"    "+i+"     "+j);
                j= mid-1;
            }
        }
        return res;
    }
}