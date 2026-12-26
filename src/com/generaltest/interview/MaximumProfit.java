package com.generaltest.interview;

public class MaximumProfit {

	public static void main(String[] args) {
		int [] prices = {7,1,5,3,6,4};
		int maxprofit = 0;
		for(int i = 1;i<prices.length;i++) {
			if(prices[i]>prices[i-1]) {
				maxprofit += prices[i]-prices[i-1];
			}
		}
		System.out.println("Maxium Profit : "+maxprofit);

	}

}
