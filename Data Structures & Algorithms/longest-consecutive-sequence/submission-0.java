class Solution {
    public int longestConsecutive(int[] nums) {
        int max = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (!map.containsKey(nums[i])) {
                int left = map.getOrDefault(nums[i] - 1, 0); // prev seqLen (end)
                int right = map.getOrDefault(nums[i] + 1, 0); // next seqLen (start)
                int seqLen = left + 1 + right; 
                map.put(nums[i], seqLen);
                map.replace(nums[i] - left, seqLen); // prev seqLen (start)
                map.replace(nums[i] + right, seqLen); // next seqLen (end)
                if (seqLen > max) {
                    max = seqLen;
                }
            } 
        }
        return max;
    }
}
