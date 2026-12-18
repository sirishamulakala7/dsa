
class Solution {
    public int numberOfSubstrings(String s,int k) {
        int n=s.length();
        int[] a=new int[26];
        int i=0;
        int ans=0;
        for(int j=0;j<n;j++) {
            a[s.charAt(j)-'a']++;
            while(a[s.charAt(j)-'a']>=k) {
                a[s.charAt(i)-'a']--;
                i++;
            }
            ans+=j-i+1;
        }
        return n*(n+1)/2-ans;
    }
}
