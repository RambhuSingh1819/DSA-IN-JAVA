class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> list = new ArrayList<>();
        if (s == null || s.isEmpty() || words == null || words.length == 0) {
            return list;
        }

        int n = s.length();
        int totalWord = words.length;
        int k = words[0].length();

        if (n < k * totalWord) {
            return list;
        }

        HashMap<String, Integer> map = new HashMap<>();
        for (String str : words) {
            map.put(str, map.getOrDefault(str, 0) + 1);
        }
        
        for (int i = 0; i < k; i++) {
            Map<String, Integer> seen = new HashMap<>();
            int left = i;
            int cnt = 0;

            for (int j = i; j + k <= n; j += k) {
                String str = s.substring(j, j + k);
                if (map.containsKey(str)) {
                    seen.put(str, seen.getOrDefault(str, 0) + 1);
                    cnt++;

                    while (seen.get(str) > map.get(str)) {
                        String seenWord = s.substring(left, left + k);
                        seen.put(seenWord, seen.get(seenWord) - 1);
                        cnt--;
                        left += k;
                    }

                    if (totalWord == cnt) {
                        list.add(left);
                    }
                } else {
                    seen.clear();
                    cnt = 0;
                    left = j + k;
                }
            }
        }
        return list;
    }
}