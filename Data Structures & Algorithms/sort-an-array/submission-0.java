class Solution {
    public static void quickSort(int[] nums , int low , int high) {

        if (nums == null || low >= high) {
            return;
        }

        // Getting a pivot :
        int pivotIndex = (int) (Math.random() * (high - low + 1) + low);
        int pivot = nums[pivotIndex];
        // Make the pivot at index : "high"
        int temp = nums[high];
        nums[high] = pivot;
        nums[pivotIndex] = temp;

        int i = low;
        int j = high - 1;
        while (i <= j) {
            if (nums[i] > pivot) {
                while (i <= j && nums[j] > pivot) {
                    j--;
                }
                if (j > i) {
                    // means we broke the loop when we reached nums[j] <= pivot :
                    temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                    i++;j--;
                } else {
                    // i and j crossed : end of array .
                    break;
                }
            } else {
                i++;
            }

        }

        temp = nums[i];
        nums[i] = nums[high];
        nums[high] = temp;

        quickSort(nums, low, i - 1);
        quickSort(nums, i + 1, high);

        
    }
    public static int[] sortArray(int[] nums){
        quickSort(nums , 0 , nums.length - 1);
        return nums;
    }
}