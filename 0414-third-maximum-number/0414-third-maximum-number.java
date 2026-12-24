class Solution {
    public int thirdMax(int[] nums) {

        long first = Long.MIN_VALUE;
        long second = Long.MIN_VALUE;
        long third = Long.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {

            int no = nums[i];

            if (no == first || no == second || no == third) {
                continue;
            }

            if (no > first) {
                third = second;
                second = first;
                first = no;
            }
            else if (no > second) {
                third = second;
                second = no;
            }
            else if (no > third) {
                third = no;
            }
        }

        return (int) (third == Long.MIN_VALUE ? first : third);
    }
}