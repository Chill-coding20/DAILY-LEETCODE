class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left=0,right;
        int maxlength = 0;
        HashSet<Character> set  = new HashSet<>();
        for(right=0;right<s.length();right++){
            char cur_car = s.charAt(right);
            while(set.contains(cur_car)){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(cur_car);
             int currentLength = right - left + 1;
             maxlength = Math.max(maxlength, currentLength);
        }
        return maxlength;
    }
}