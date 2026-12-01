class Solution {
    public boolean isPalindrome(String s) {
        String sn = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        System.out.println(sn);
        int i = 0; 
        int j = sn.length() - 1;
        while(i<j){
            if(sn.charAt(i) != sn.charAt(j)){
                return false;
            }
            

            
            i++;
            j--;
        }
        return true;
    }
}
