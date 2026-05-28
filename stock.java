public class Stock {
    public static void BuyAndSellStock(int price[]){
        int buyprice=Integer.MAX_VALUE;
        int maxProfit=0;
        for(int i=0;i<price.length;i++){
            if(buyprice<price[i]){
                int profit=price[i]-buyprice;
                maxProfit=Math.max(profit, maxProfit);
            }else{
                buyprice=price[i];
            }
        }
        System.out.println("The profit is :"+maxProfit);
    }
    public static void main(String[] args) {
        int price[]={7,1,5,3,6,4};
        BuyAndSellStock(price);
    }
}
