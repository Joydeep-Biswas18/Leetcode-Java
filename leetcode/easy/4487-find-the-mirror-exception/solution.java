class Solution {
    public int findMirrorException(int[] nums) {
        int i = 0;
        int ans = -1;
        while (i < nums.length) {
            boolean found = false;
            for (int j = 0; j < nums.length; j++) {
                if (reverse_number(nums[i]) == nums[j]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                ans = nums[i];
                break;
            }
            i++;

        }
        return ans;
    }

    public static int reverse_number(int nums) {
        int rev = 0;
        while (nums > 0) {
            int digit = nums % 10;
            rev = rev * 10 + digit;
            nums = nums / 10;
        }
        return rev;
    }
}