class Solution {
    public String multiply(String num1, String num2) {
        if ("0".equals(num1) || "0".equals(num2)) {
            return "0";
        }
        int n = num1.length();
        int m= num2.length();

        int[] carry = new int[n+m];

        for(int i = n-1; i >= 0 ; i--){
            int d1 = num1.charAt(i)-'0';
            for(int j = m-1; j >= 0; j--){
                int d2 = num2.charAt(j)-'0';
                int sum = (d1 * d2) + carry[i+j+1];
                carry[i+j+1] = sum % 10;
                carry[i+j] += sum / 10; 
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int num : carry){
            if(!(num == 0 && sb.length() == 0)){
                sb.append(num);
            }
        }
        return  (sb.length() == 0) ? "0": sb.toString();
        
    }
}