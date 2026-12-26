class Solution {
    public int numberOfSubarrays(int[] nums,int k) {
        return atMost(nums,k)-atMost(nums,k-1);
    }
    private int atMost(int[] nums,int k) {
        if (k<0) return 0;
        int left=0;
        int count=0;
        for (int right=0;right<nums.length;right++) {
            k-=nums[right]&1;
            while (k<0) {
                k+=nums[left]&1;
                left++;
            }
            count+=right-left+1;
        }
        return count;
    }
}