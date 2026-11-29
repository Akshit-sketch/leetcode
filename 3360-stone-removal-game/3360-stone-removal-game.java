class Solution {
    public boolean canAliceWin(int n) {
        int count = 10;
        while(n >= 0){
            if(n-count >= 0){
                n -= count;
                count--;
            }
            else{
                if(count % 2 == 0)return false;
                else return true;
            }
        }
        return true;
    }
}