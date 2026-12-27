class Solution {
    public String trafficSignal(int timer) {
        if(timer == 0) return "Green";
        if(timer > 0 && timer < 30) return "Invalid";
        if(timer == 30) return "Orange";
        if(timer > 30 && timer <= 90) return "Red";
        if(timer > 90) return "Invalid"; 
        return "Invalid";  
    }
}