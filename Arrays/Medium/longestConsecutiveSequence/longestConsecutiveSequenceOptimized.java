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