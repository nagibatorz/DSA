import java.util.Random;

class Solution {
    private Random rand = new Random();

    public int findKthLargest(int[] nums, int k) {
        // We want the Kth largest, which is index (length - k) in a sorted array
        int target = nums.length - k;
        return quickSelect(nums, 0, nums.length - 1, target);
    }

    private int quickSelect(int[] nums, int left, int right, int target) {
        if (left == right) {
            return nums[left];
        }

        int pivotIndex = left + rand.nextInt(right - left + 1);
        int pivot = nums[pivotIndex];

        // 3-way partitioning pointers
        int low = left;
        int mid = left;
        int high = right;

        while (mid <= high) {
            if (nums[mid] < pivot) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] > pivot) {
                swap(nums, mid, high);
                high--;
            } else {
                // nums[mid] == pivot
                mid++;
            }
        }

        // At this point:
        // [left, low - 1] contains elements < pivot
        // [low, high] contains elements == pivot
        // [high + 1, right] contains elements > pivot

        if (target >= low && target <= high) {
            // Target falls inside the block of identical elements! We are done.
            return nums[target];
        } else if (target < low) {
            return quickSelect(nums, left, low - 1, target);
        } else {
            return quickSelect(nums, high + 1, right, target);
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}