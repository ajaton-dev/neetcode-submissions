class Solution {
    public int stringToInt(String str, int defaultValue) {
        if (str == null || str.trim().isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(str.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
    public String encode(List<String> strs) {
        // ["-" , "ç" , ... , "àz"] --> "1#-1#ç ... 2#àz"
        StringBuilder result = new StringBuilder();
        for (String s : strs) {
            result.append(s.length() + "#" + s);
        }
        return result.toString();
    }

    public List<String> decode(String str) {
        // "1#-22#ç... 99999#àzoadijoazijd..."
        // 3|#|a|b|c| 
        // 0|1|2|3|4|5
        List<String> result = new ArrayList<>();

        int i = 0;
        while (i < str.length()) {
            StringBuilder sb = new StringBuilder();
            while (str.charAt(i) != '#') {
                sb.append(str.charAt(i));
                i++;
            }
            //System.out.println(Integer.parseInt(sb.toString()));// Why is the output here "5\n55"
            int length = stringToInt(sb.toString(), 0);
            i++;
            result.add(str.substring(i, i + length));
            i = i + length;
        }

        return result;
    }

    /*int i = 0;
        while(i<str.length()){
            //int length = 0;
            int j = i;
            while(str.charAt(i) != '#'){
                j++;
            }
            int length = stringToInt(str.substring(i,j) , 0);

            i+=j;
            result.add(str.substring(i, i+length));
            i+=length;
        }
    */
}
