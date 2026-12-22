class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                list.add(freq[i]);
            }
        }

        Collections.sort(list);

        int count = 0;
        int deletions = 0;

        while (list.size() - count > k) {
            deletions += list.get(count);
            count++;
        }

        return deletions;
    }
}