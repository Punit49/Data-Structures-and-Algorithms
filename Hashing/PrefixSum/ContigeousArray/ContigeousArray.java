import java.util.*;
class ContigeousArray {
    public static int findMaxLength(int[] nums) {
        HashMap<Integer, Integer> prefixSum = new HashMap<>();
        prefixSum.put(0, -1);
        int sum = 0;
        int longest = 0;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 0) nums[i] = -1;
            sum += nums[i];
            if(prefixSum.get(sum) != null){
                longest = Math.max(longest, i - prefixSum.get(sum));
            } else {
                prefixSum.put(sum, i);
            }
        }
            
        return longest;
    }
    public static void main(String[] args) {
        int[] nums = {0,1,1,1,1,1,0,0,0};
        System.out.println(findMaxLength(nums));
    }
}   

// Complexity Analysis
// - Time Complexity: O(n) – Traverse the array once.
// - Space Complexity: O(n) – HashMap stores prefix sums and their first indices.

// * LC- 535 -> https://leetcode.com/problems/contiguous-array/description/