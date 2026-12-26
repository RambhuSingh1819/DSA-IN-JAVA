class Solution {
    public String sortVowels(String s) {
        char[] arr = {'A','a','E','e','i','I','o','O','u','U'};
        char[] array = s.toCharArray();
        Set<Character> set = new HashSet<>();
        for(char ch : arr) set.add(ch);
        Map<Character,Integer> map = new HashMap<>();
        for(char ch : array){
            if(set.contains(ch)){
                map.put(ch,map.getOrDefault(ch,0)+1);
            }
        }
        PriorityQueue<Map.Entry<Character, Integer>> pq = new PriorityQueue<>(
            (a, b) -> Character.compare(a.getKey(), b.getKey())
        );
        pq.addAll(map.entrySet());

        for(int i = 0; i < s.length(); i++){
            if(set.contains(array[i])){
                Map.Entry<Character,Integer> small = pq.peek();
                array[i] = small.getKey();
                if(small.getValue() == 1) pq.poll();
                else small.setValue(small.getValue()-1);
            }
        }
        return new String(array);
    }
}