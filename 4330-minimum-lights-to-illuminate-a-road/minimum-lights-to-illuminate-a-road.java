class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] check = new int[n+1];
        for(int i = 0; i < n; i++){
            int bulb = lights[i];
            if(bulb > 0){
                int back = Math.max(0,i-bulb);
                int front = Math.min(n-1,i+bulb);
                check[back]++;
                check[front+1]--;
            }
        }
        int cover = 0;
        int darkLen = 0;
        int ans = 0;
        for(int i = 0; i < n; i++){
            cover += check[i];
            if(cover == 0){
                darkLen++;
            }else{
                ans += (darkLen+2)/3;
                darkLen = 0;
            }
        }
        ans += (darkLen+2)/3;
        return ans;
    }
}