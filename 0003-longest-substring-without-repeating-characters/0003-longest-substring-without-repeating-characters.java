class Solution {
    public int lengthOfLongestSubstring(String s) {
        char[] h =s.toCharArray(); 
        HashSet<Character> set = new HashSet<>();
        int left =0;
        int max =0;
        for(int r =0;r<h.length;r++){
            while(set.contains(h[r])){
                set.remove(h[left]);
                left++;
            }
                set.add(h[r]);
            max = Math.max(max,r-left+1);
            
        }
        return max;
    }
}