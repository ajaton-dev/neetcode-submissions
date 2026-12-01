class Solution {
    public void sortColors(int[] nums) {
        int[] bucket = new int[nums.length];
        int red = 0;int white = 0;int blue = 0;
        for(int i = 0 ; i<nums.length ; i++){
            switch(nums[i]){
            case 0 :
                red++;break;
            case 1 : 
                white++;break;
            case 2 : 
                blue++;break;
            default : return;
            }
        }
        int i = 0;
        while(i<nums.length && red != 0){
            nums[i] = 0;
            red--;
            i++;
        }
        while(i<nums.length && white != 0){
            nums[i] = 1;
            white--;
            i++;
        }while(i<nums.length && blue != 0){
            nums[i] = 2;
            blue--;
            i++;
        }
    }
}