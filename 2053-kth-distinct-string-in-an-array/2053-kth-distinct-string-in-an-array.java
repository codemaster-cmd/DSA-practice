class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;

        HashMap<String, Integer> map = new HashMap<>();

        // Calculate string frequencies
        for (String str : arr) {
            map.put(str, map.getOrDefault(str, 0) + 1);
        }

        // Create ordered frequency array
        int[] freq = new int[n];

        for (int i = 0; i < n; i++) {
            freq[i] = map.get(arr[i]);
        }

        // Store distinct strings
        ArrayList<String> unique = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (freq[i] == 1) {
                unique.add(arr[i]);
            }
        }

        // Check whether kth distinct string exists
        if (unique.size() < k) {
            return "";
        }

        return unique.get(k - 1);
    }
}