class Solution {
    public int maxProfit(int[] prices) {
        int maxDiff=0;
        int minPrice=Integer.MAX_VALUE;
        for(int price:prices){
            minPrice=price<minPrice
                ?price
                :minPrice;
            maxDiff=(price-minPrice)>maxDiff
                ? price-minPrice
                :maxDiff;    
        }
        return maxDiff;
    }
}