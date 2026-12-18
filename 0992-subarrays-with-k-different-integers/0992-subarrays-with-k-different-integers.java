
import java.util.*;
class Solution {
    public int subarraysWithKDistinct(int[] nums,int k) {
        return count(nums,k)-count(nums,k-1);
    }
    int count(int[] nums,int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int i=0,ans=0;
        for(int j=0;j<nums.length;j++) {
            map.put(nums[j],map.getOrDefault(nums[j],0)+1);
            while(map.size()>k) {
                map.put(nums[i],map.get(nums[i])-1);
                if(map.get(nums[i])==0) map.remove(nums[i]);
                i++;
            }
            ans+=j-i+1;
        }
        return ans;
    }
}
