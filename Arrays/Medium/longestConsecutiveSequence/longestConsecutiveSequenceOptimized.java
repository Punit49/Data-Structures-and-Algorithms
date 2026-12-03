import java.util.HashSet;

public class longestConsecutiveSequenceOptimized {
    public static int longestSeq(int[] nums){
        int n = nums.length;
        if(n == 0) return 0;
        int longest = 1;
        HashSet<Integer> set = new HashSet<>();

        for(int x: nums) set.add(x);

        for(int x: set){
            if(!set.contains(x - 1)){
                int k = x;
                int count = 1;

                while(set.contains(k + 1)){
                    count++;
                    k++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }

    public static void main(String[] args){
        int[] nums = {101, 4, 100, 2, 1, 3};
        System.out.println(longestSeq(nums));
    }
}

// Time ->  O(3n) -> O(n)
// Space - O(n)
// Leetcode 128 -> Longest Consecutive Sequence -> https://leetcode.com/problems/longest-consecutive-sequence/description/



// Intuition
// The main idea is to use a HashSet to perform fast lookups.
// 1. Insert all array elements into a HashSet. This removes duplicates.
// 2. Iterate through the HashSet.
// 3. For every element x, check whether x - 1 exists.
// 4. If x - 1 exists, skip it because it is not the starting point of a sequence.
// 5. If x - 1 doesn't exist, x is the starting point.
// 6. Keep checking x + 1, x + 2, etc., and count consecutive elements.
// 7. Update the maximum length.