class Solution {

    public void reverse(int start, int end, int nums[]) {

        while (start < end) {

            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;

            start++;
            end--;
        }
    }

    public void rotate(int[] nums, int k) {

        int n = nums.length;

        k = k % n;

        // Step 1: Reverse complete array
        reverse(0, n - 1, nums);

        // Step 2: Reverse first k elements
        reverse(0, k - 1, nums);

        // Step 3: Reverse remaining elements
        reverse(k, n - 1, nums);
    }
}