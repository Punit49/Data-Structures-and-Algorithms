import java.util.Arrays;

public class longestConsecutiveSequenceBetter{
    public static int longestSeq(int[] arr){
        Arrays.sort(arr);
        int longest = 1;
        int lastSmall = Integer.MIN_VALUE;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i] - 1 == lastSmall){
                count++;
                lastSmall = arr[i];
            } else if(arr[i] != lastSmall){
                count = 1;
                lastSmall = arr[i];
            }
            longest = Math.max(longest, count);
        }

        return longest;
    }
    public static void main (String[] args){
        int[] nums = {15, 13, 12, 19, 11, 10, 14};
        System.out.println(longestSeq(nums));
    }
}

// Time ->  O(n log n)
// Space - O(1)
// Leetcode 128 -> Longest Consecutive Sequence -> https://leetcode.com/problems/longest-consecutive-sequence/description/