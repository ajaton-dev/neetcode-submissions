class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())return false;
        int sl = s.length(); int tl = t.length();
        
        Map<Character, Integer> map = new HashMap<>();

        for(int i = 0 ; i<sl ; i++){
            char c = s.charAt(i);
            map.put(c , map.getOrDefault(c , 0) + 1);
        }

        for(int i = 0 ; i<tl ; i++){
            char c = t.charAt(i);
            map.put(c , map.getOrDefault(c , 0) - 1);
        }


        for(Map.Entry<Character,Integer> e : map.entrySet()){
            if(e.getValue() != 0){
                return false;
            }   
        }

        return true;

    }
}
