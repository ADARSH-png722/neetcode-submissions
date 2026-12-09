class Solution {
    public int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int prefixSum = 0;
        int ans = 0;

        // Empty prefix has occurred once
        map.put(0, 1);

        for(int i = 0; i < nums.length; i++) {

            // Calculate running prefix sum
            prefixSum += nums[i];

            // Check if previous prefix exists
            int remaining = prefixSum - k;

            ans += map.getOrDefault(remaining, 0);

            // Store frequency of current prefix
            map.put(prefixSum,
                    map.getOrDefault(prefixSum, 0) + 1);
        }

        return ans;
    }
}

        

    
