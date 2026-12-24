class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> answer = new ArrayList<>();
        Arrays.sort(nums); // sort
        for (int i = 0; i < nums.length; i++) {
            if (i > 0) { // dupe check
                if (nums[i] == nums[i - 1]) {
                    continue;
                }
            }
            if (nums[i] > 0) { // in a sorted array, for a > i: nums[a] > 0
                continue; // we begin checking trips beyond i, so never sums to zero
            }
            int target = 0 - nums[i];
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int curr = nums[left] + nums[right];
                if (curr > target) { // sum shld decrease
                    right--;
                } else if (curr < target) { // sum shld increase
                    left++;
                } else { // we got a threeSum
                    List<Integer> triplet = List.of(nums[i], nums[left], nums[right]);
                    answer.add(triplet); // add to the list
                    // resetting pointers will result in inf loop
                    left++;
                    right--;
                    // we shld skip duplicate values to ensure no duplicate triplets
                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    } 
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                    continue; // we can continue searching
                }
            }
        }
        return answer;
    }
}
