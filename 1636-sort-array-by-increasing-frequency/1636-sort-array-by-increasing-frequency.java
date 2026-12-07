class Solution {
    public int[] frequencySort(int[] nums) {
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = new PriorityQueue<>(
                (a, b) -> (a.getValue() != b.getValue()) ? Integer.compare(a.getValue(), b.getValue())
                        : Integer.compare(b.getKey(), a.getKey()));

        Map<Integer, Integer> freq = new HashMap<>();

        for (int n : nums) {
            freq.put(n, freq.getOrDefault(n, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> f : freq.entrySet()) {
            minHeap.offer(f);
        }

        int i = 0;
        while (!minHeap.isEmpty()) {
            Map.Entry<Integer, Integer> f = minHeap.poll();
            int k = f.getKey(), v = f.getValue();

            while (v-- > 0) {
                nums[i] = k;
                i++;
            }
        }

        return nums;
    }
}