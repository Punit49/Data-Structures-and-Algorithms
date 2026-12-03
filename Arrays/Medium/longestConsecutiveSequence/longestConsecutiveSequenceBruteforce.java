public class longestConsecutiveSequenceBruteforce{
    public static boolean ls(int[] arr, int x){
        for(int i: arr){
            if(i == x) return true;
        }
        return false;
    }
    public static int longestSeq(int[] arr){
        int longest = 1;
        
        for(int x: arr){
            int num = x;
            int count = 1;
            while(ls(arr, num + 1)){
                num++;
                count++;
            }
            longest = Math.max(longest, count);
        }
        return longest;
    }
    public static void main (String[] args){
        int[] nums = {15, 13, 12, 19, 11, 10, 9};
        System.out.println(longestSeq(nums));
    }
}

// Time -> somewhere around O(n^2)
// Space - O(1)

// Leetcode 128 -> Longest Consecutive Sequence -> https://leetcode.com/problems/longest-consecutive-sequence/description/