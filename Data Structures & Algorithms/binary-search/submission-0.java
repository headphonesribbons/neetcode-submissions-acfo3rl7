class Solution {
    public int search(int[] nums, int target) {
        int left = 0; // lower bound
        int right = nums.length - 1; // upper bound 
        while (left <= right) { // if we haven't traversed the whole list
            int mid = (left + right) / 2; // find the mid index
            if (target > nums[mid]) { // if our target is larger,
                left = mid + 1; // increase the lower bound
                continue; // go to the next iteration
            } else if (target < nums[mid]) { // else if our target is smaller,
                right = mid - 1; // decrease the upper bound
                continue; // go to the next iteration
            } else { // else we found the target! 
                return mid; // return its index
            } 
        } // anddd if we didn't find an answer, target does not exist in nums
        return -1; 
    }
}
