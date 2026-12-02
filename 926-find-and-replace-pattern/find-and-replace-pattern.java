class Solution {
    public List<String> findAndReplacePattern(String[] words, String pattern) {
        List<String> list = new ArrayList<>();
        int n = pattern.length();
        for(String s : words){
            if(s.length() == n){
                if(isIsomorphic(s,pattern)){
                    list.add(s);
                }
            }
        }
        return list;
    }
    public boolean isIsomorphic(String a, String b){
        int[] strA = new int[26];
        int[] strB = new int[26];
        for(int i = 0; i < b.length(); i++){
            int chA = a.charAt(i)-'a';
            int chB = b.charAt(i)-'a';
            if(strA[chA] != strB[chB]) return false;
            strA[chA] = i + 1;
            strB[chB] = i + 1;
        }
        return true;
    }
}