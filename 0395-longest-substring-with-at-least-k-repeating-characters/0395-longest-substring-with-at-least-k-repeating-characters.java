
class Solution {
    public int longestSubstring(String s,int k) {
        int max=0;
        for(int t=1;t<=26;t++) {
            int[] a=new int[26];
            int i=0,j=0,unique=0,valid=0;
            while(j<s.length()) {
                int x=s.charAt(j)-'a';
                if(a[x]==0) unique++;
                a[x]++;
                if(a[x]==k) valid++;
                while(unique>t) {
                    int y=s.charAt(i)-'a';
                    if(a[y]==k) valid--;
                    a[y]--;
                    if(a[y]==0) unique--;
                    i++;
                }
                if(unique==valid) max=Math.max(max,j-i+1);
                j++;
            }
        }
        return max;
    }
}
