class Candidate {
    int value;
    int frequency;
    public Candidate() {
        value = -1;
        frequency = 0;
    }
    public Candidate(int val) {
        this.value = val;
        frequency = 1;
    }
    public boolean isDead() {
        return frequency == 0;
    }
    public void decrement() {
        if (!this.isDead()) {
            frequency--;
        }
    }
    public void increment() {
        frequency++;
    }
}
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        if (nums == null || nums.length < 1)
            return new ArrayList<>();
        ;
        if (nums.length == 1) {
            return new ArrayList<>(List.of(nums[0]));
        }
        if (nums.length == 2) {
            if (nums[0] == nums[1]) {
                return new ArrayList<>(List.of(nums[0]));
            }
            return new ArrayList<>(List.of(nums[0], nums[1]));
        }
        Candidate c1;
        Candidate c2;
        if(nums[0] == nums[1]){
            c1 = new Candidate(nums[0]);
            c1.increment();
            c2 = new Candidate();
        }else{
            c1 = new Candidate(nums[0]);
            c2 = new Candidate(nums[1]);
        }
        
        for (int i = 2; i < nums.length; i++) {
            if (nums[i] == c1.value) {
                c1.increment();
            } else if (nums[i] == c2.value) {
                c2.increment();
            } else if (c1.isDead()) {
                c1.value = nums[i];
                c1.frequency = 1;
            } else if (c2.isDead()) {
                c2.value = nums[i];
                c2.frequency = 1;
            } else {
                c1.decrement();
                c2.decrement();
            }

            /*switch(nums[i]){
                case c1.value :
                    c1.increment();
                    break;
                case c2.value :
                    c2.increment();
                    break;
                default :
                    c1.decrement();c2.decrement();
                    if(c1.isDead()){
                        c1.value = nums[i];
                        c1.frequency = 1;
                    }else if(c2.isDead()){
                        c2.value = nums[i];
                        c2.frequency = 1;
                    }
                break;
            }*/
        }
        int occ1 = 0;
        int occ2 = 0;
        for (int num : nums) {
            if (num == c1.value) {
                occ1++;
            } else if (num == c2.value) {
                occ2++;
            } else {
            }
        }

        if (occ1 > nums.length / 3 && occ2 > nums.length / 3) {
            return new ArrayList<>(List.of(c1.value, c2.value));
        } else if (occ1 > nums.length / 3) {
            return new ArrayList<>(List.of(c1.value));
        } else if (occ2 > nums.length / 3) {
            return new ArrayList<>(List.of(c2.value));
        } else {
            return new ArrayList<>();
        }
    }
}