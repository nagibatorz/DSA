class Solution {
    Random rand = new Random();
    public int findKthLargest(int[] nums, int k) {
        int target = nums.length - k;
        return quickSelect(nums, 0, nums.length - 1, target);
    }

    private int quickSelect(int[] nums, int left, int right, int target){
        // 2. Pick a random pivot index within the current window
        int pivotIdx = left + rand.nextInt(right - left + 1);
        int pivot = nums[pivotIdx];

        // swap pivot and the last element for simplicity
        int temp = nums[pivotIdx];
        nums[pivotIdx] = nums[right];
        nums[right] = temp;

        // initialize pointer to track next swap position
        int p = left;

        // perform the swaps
        for(int i = left; i < right; i++){
            if(nums[i] <= pivot){
                temp = nums[p];
                nums[p] = nums[i];
                nums[i] = temp;
                p++;
            }
        }
        // place pivot in the correct position
        temp = nums[p];
        nums[p] = nums[right];
        nums[right] = temp;

        if(p > target){ // drop right half because pivot is too high
            return quickSelect(nums, left, p - 1, target);
        } else if(p < target){ // drop left half because pivot is too low
            return quickSelect(nums, p+1, right, target);
        } else{ // found the answer
            return nums[p];
        }
    }
}