class Solution {
    public int reverse(int x) {
        int mul = 0;
        while(x != 0){
            int lastDigit = x%10;
            if(mul>Integer.MAX_VALUE/10 || mul<Integer.MIN_VALUE/10){
                return 0;
            }
            
            mul = (mul*10)+lastDigit;
            x = x/10;
        }
        return mul;
    }
}