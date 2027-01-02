class Solution {
    public int secondHighest(String s) {
        int max = Integer.MIN_VALUE;
        int secmax = Integer.MIN_VALUE;
        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                if(ch - '0' > max){
                    secmax = max;
                    max = ch - '0';
                }
                else if(ch - '0' < max && ch - '0' > secmax){
                    secmax = ch - '0';
                }
            }
        }
        return secmax == Integer.MIN_VALUE ? -1 : secmax;
    }
}