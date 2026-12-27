class Solution {
    public int maxBottlesDrunk(int numBottles, int numExchange) {
        int empty = numBottles;
        int drank = numBottles;
        while(empty >= numExchange){
            empty -= numExchange;
            numExchange++;
            drank++;
            empty++;
        }
        return drank;
    }
}