class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int mins=0;
        while(numChildren>0 || numAdults>0){
            numChildren-=8;
            numAdults-=4;

            if(numAdults<0){
                // unused candies in adult's allocation, subtracted from children's queue,
                numChildren-=Math.abs(numAdults);
                numAdults=0;
            }
            // if numchildren becomes negative, means candies have been distributed to all children  ahead of bob and himself
            if(numChildren<0)
            return mins;

            mins+=5;
        }
        return mins;
    }
}