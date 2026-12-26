import java.util.PriorityQueue;
class Solution {
    public int shortestSubarray(int[] nums,int k) {
        int n=nums.length;
        int minLen=n+1;
        long currSum=0;
        PriorityQueue<long[]> pq=new PriorityQueue<>((a,b)->Long.compare(a[0], b[0]));
        for (int i=0;i<n;i++) {
            currSum+=nums[i];
            if (currSum>=k) {
                minLen=Math.min(minLen,i+1);
            }
            while (!pq.isEmpty()&&currSum-pq.peek()[0]>=k) {
                long[] prev=pq.poll();
                minLen=Math.min(minLen, (int) (i-prev[1]));
            }
            pq.offer(new long[]{currSum,i});
        }
        return minLen<=n?minLen:-1;
    }
}