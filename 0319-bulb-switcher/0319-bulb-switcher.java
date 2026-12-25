class Solution {
    public int bulbSwitch(int n) {
        // Optimal Approach : Instead of counting all the perfect squares we can just say that till n there are underoot n perfect squares 
        return (int)Math.sqrt(n);
    }
}