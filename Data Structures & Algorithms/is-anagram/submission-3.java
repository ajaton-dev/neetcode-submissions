class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())return false;
        int si = 0; int ti = 0;
        int[] counts = new int[26];
        
        for(int i = 0 ; i<s.length() ; i++){
            counts[s.charAt(i) - 'a']++;// counts[r - a = 114 - 97 = 17] --> 1
            counts[t.charAt(i) - 'a']--;// counts[c - a = 99 - 97 = 2] --> -1
        }

        for(int count : counts){
            if(count != 0)return false;
        }
        return true;
    }
}
