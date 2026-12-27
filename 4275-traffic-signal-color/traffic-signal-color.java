class Solution {
    public String trafficSignal(int timer) {
        String s1="Green";
        String s2="Orange";
        String s3="Red";
        String s4="Invalid";
        if(timer == 0){
            return s1;
        }else if(timer == 30){
            return s2;
        }else if(timer > 30 && timer <= 90){
            return s3;
        }
        return s4;
    }
}