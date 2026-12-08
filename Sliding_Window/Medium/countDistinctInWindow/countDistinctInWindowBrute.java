import java.util.*;

class countDistinctInWindowBrute{
    public static ArrayList<Integer> countDistinct(int arr[], int k){
        int n = arr.length;
        ArrayList<Integer> result = new ArrayList<>();
        
        for(int i = 0; i <= n - k; i++){
            HashSet<Integer> set = new HashSet<>();
            if(i + k <= n){
                for(int j = i; j < i + k; j++){
                    set.add(arr[j]);
                }
                result.add(set.size());
            }
        }
        return result;
    }
    public static void main(String[] args) {
        int[] arr= {1, 2, 1, 3, 4, 2, 3};
        System.out.println(countDistinct(arr, 4));
    }
}

// Time Complexity -> O(n × k)
// Space Complexity -> - HashSet stores at most k distinct elements → O(k).
    // - ArrayList stores n - k + 1 results → O(n).
    // Final Space Complexity: O(n + k) = O(n)
    
// GFG -> https://www.geeksforgeeks.org/problems/count-distinct-elements-in-every-window/1