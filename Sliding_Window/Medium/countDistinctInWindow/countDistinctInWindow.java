import java.util.*;

class countDistinctInWindow{
    public static ArrayList<Integer> countDistinct(int arr[], int k){
        HashMap<Integer, Integer> map = new HashMap<>();
        ArrayList<Integer> ans = new ArrayList<>();
        int n = arr.length;

        for(int i = 0; i < k - 1; i++){
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        int i = 0, j = k - 1;
        while(j < n){
            map.put(arr[j], map.getOrDefault(arr[j], 0) + 1);
            ans.add(map.size());
            int freq = map.get(arr[i]);
            if(freq == 1) map.remove(arr[i]);
            else map.put(arr[i], map.get(arr[i]) - 1);
            i++; j++;
        }

        return ans;
    }
    public static void main(String[] args) {
        int[] arr= {1, 2, 1, 3, 4, 2, 3};
        System.out.println(countDistinct(arr, 4));
    }
}


// Time Complexity -> O(n)
// - Auxiliary Space Complexity: \(O(k)\)
// - Total Space Complexity: O(n + k) = O(n) including the result ArrayList.

// GFG -> https://www.geeksforgeeks.org/problems/count-distinct-elements-in-every-window/1