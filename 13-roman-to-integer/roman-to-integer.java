class Solution {   
    public int romanToInt(String s) {
        int n = s.length();
        if(n == 1) return check(s.charAt(0));
        int sum = 0;
        for(int i = 0 ; i < n; i++){
            int left = check(s.charAt(i));
            if(i < n-1){
                int right = check(s.charAt(i+1));
                if(left < right) sum -= left;
                else sum += left;
            }else sum += left;
        }
        return sum;
    }
    public int check(char ch){
        return switch(ch){
            case  'I' ->  1; 
            case 'V' ->5; 
            case 'X' -> 10 ;
            case 'L' -> 50; 
            case 'C' -> 100; 
            case 'D' -> 500; 
            case 'M' -> 1000;
            default -> 0;
        };
    }
}