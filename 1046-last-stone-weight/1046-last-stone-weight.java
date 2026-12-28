class Solution {
    public int lastStoneWeight(int[] stones) {
        List<Integer> arr = new ArrayList<>();

        for (int stone : stones) {
            arr.add(stone);
        }

        while (arr.size() > 1) {

            int y = Integer.MIN_VALUE;
            int x = Integer.MIN_VALUE;

            // Find the two heaviest stones
            for (int i = 0; i < arr.size(); i++) {
                if (arr.get(i) > y) {
                    x = y;
                    y = arr.get(i);
                } else if (arr.get(i) > x) {
                    x = arr.get(i);
                }
            }

            // Remove both original stones
            arr.remove(Integer.valueOf(y));
            arr.remove(Integer.valueOf(x));

            // Smash the stones
            if (y != x) {
                int z = y - x;
                arr.add(z);
            }
        }

        if (arr.isEmpty()) {
            return 0;
        }

        return arr.get(0);
    }
}