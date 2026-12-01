class Solution{
    public String longestCommonPrefix(String[] strs){
        if(strs == null || strs.length < 1)return "";
        
        String prefix = strs[0];

        for(int i = 1 ; i<strs.length ; i++){
            String cur = strs[i];
            String newPrefix = "";
            int j = 0;
            while(j < cur.length() && j<prefix.length() && prefix.charAt(j) == cur.charAt(j)){    
                newPrefix = newPrefix + cur.charAt(j); 
                j++;
            }
            prefix = newPrefix;
        }
        return prefix;
    }
}