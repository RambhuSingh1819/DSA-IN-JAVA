class Solution {
    public String reverseVowels(String s) {
        char chr[] = {'A','E','I','O','U','a','e','i','o','u'};
        Set<Character> set = new HashSet<>();
        for(char ch : chr) set.add(ch);
        char[] arr = s.toCharArray();
        int i = 0;
        int j = arr.length-1;
        while(i < j){
            while(i < j && !set.contains(arr[i])) i++;
            while(j > i && !set.contains(arr[j])) j--;
            if(i < j){
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
        }
        return new String(arr);
    }
}