import java.util.*;
class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        if(p.length()>s.length()) return ans;
        int[] a = new int[26];
        int[] b = new int[26];
        for(int i=0;i<p.length();i++) {
            a[s.charAt(i)-'a']++;
            b[p.charAt(i)-'a']++;
        }
        for(int i=0;i<=s.length()-p.length();i++) {
            if(Arrays.equals(a,b)) ans.add(i);
            if(i+p.length()<s.length()) {
                a[s.charAt(i)-'a']--;
                a[s.charAt(i+p.length())-'a']++;
            }
        }
        return ans;
    }
}