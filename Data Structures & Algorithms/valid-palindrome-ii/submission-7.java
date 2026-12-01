class Solution {
    public boolean validPalindrome(String s) {
        int low = 0;
        int high = s.length() - 1;

        while(low < high){
            if(s.charAt(low) != s.charAt(high)){
                return  ((low > 0)
                        ?isPalindrom(s.substring(0 , low)+s.substring(low + 1 , s.length()))
                        :isPalindrom(s.substring(low+1 , s.length()))) 
                ||      ((high + 1 < s.length())
                        ?isPalindrom(s.substring(0,high) + s.substring(high + 1 , s.length()))
                        :isPalindrom(s.substring(0,high)));
            }else{
                high--;
                low++;
            }
        }
        return true;
    }
    public boolean isPalindrom(String s){
        int low = 0;
        int high = s.length() - 1;
        while(low <= high){
            if(s.charAt(high) != s.charAt(low)){
                return false;
            }else{
                low++;
                high--;
            }
        }
        return true;
    }
}