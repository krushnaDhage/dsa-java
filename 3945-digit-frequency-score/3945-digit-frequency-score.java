class Solution {
    public int digitFrequencyScore(int n) {
        HashMap<Integer, Integer> map = new HashMap<>();
        while (n > 0) {
            int digit = n % 10;
            if (map.containsKey(digit)) {
                map.put(digit, map.getOrDefault(digit, 0) + 1);
            } else {
                map.put(digit, 1);
            }
            n = n / 10;
        }
        int score = 0;
        for (int key : map.keySet()) {
           score=score+(key*map.get(key));
        }
        return score;
    }
}