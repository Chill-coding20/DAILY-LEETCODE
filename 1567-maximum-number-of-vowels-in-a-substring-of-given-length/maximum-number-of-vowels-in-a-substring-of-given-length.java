class Solution {
    public int maxVowels(String s, int k) {
        int maxV = 0;
        int winV= 0;
        Set<Character> vowels = new HashSet<>();
        vowels.add('a');
        vowels.add('e');
        vowels.add('i');
        vowels.add('o');
        vowels.add('u');

        for(int i=0;i<k;i++){
            if(vowels.contains(s.charAt(i)))
            winV++;
        }
        maxV=winV;

        for(int i=k;i<s.length();i++){
            if(vowels.contains(s.charAt(i-k))){
                winV--;
            }
            if(vowels.contains(s.charAt(i)))
                winV++;

            maxV = Math.max(winV,maxV);
        }
return maxV;
    }
}