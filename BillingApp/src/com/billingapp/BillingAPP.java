package com.billingapp;

import java.util.*;

public class BillingAPP {

	public static void main(String[] args)

	{
		Scanner scan = new Scanner(System.in);
		// intitlization of cart....
		String[] items = { "apple", "mango", "milk", "chicken", "rice", "mutton", "noodles", "beer", "water",
				"tomato", };
		float[] prices = { 0.90f, 1.5f, 3.3f, 1.2f, 5.4f, 3.7f, 2.2f, 1.1f, 0.80f, 6.5f };
		float totalBill = 0;
		int count =0;
		System.out.println("Scan your item here and click on finish once completed");
		while (true) {

			while (true) {
				try {
					System.out.println("enter the item to scan");
					String userInput = scan.nextLine();
					if (userInput.equalsIgnoreCase("finish")) {
						System.out.println("thank you for shopping with us :) have a nice day");
						System.out.println("total bill amount is: " + totalBill);

						//Check for eligible discount on shopping...
						if(totalBill>=10.0)
						{
							System.out.println("congrats you are eligible for 10% Discount");
							float discountPrice = totalBill * 0.10f;
							float totalBillAmount = totalBill-discountPrice;
							System.out.println("total bill amount: \t"+totalBill+"\ndiscount price: \t "+discountPrice+"\ntotal amount \t"+totalBillAmount);
						}
						break;
					}
					// search for item in the stock list

					int itemIndex = -1;
					for (int i = 0; i < items.length; i++) {
						if (userInput.equalsIgnoreCase(items[i])) {
							itemIndex = i;
							count++;
							System.out.println("item: \t " + items[i] + " price : \t" + prices[i]);
							break;
						}
					}
					// throw error if item not found in stock
					if (itemIndex == -1) {
						throw new ItemNotFoundException(userInput + " not found in the stock :) please try again");
					}
					// item quantity checking ...
					System.out.println("enter the quantity of item: ");
					int qty = scan.nextInt();
					scan.nextLine();

					// calculating the fare of item
					float costOfItem = prices[itemIndex] * qty;
					totalBill += costOfItem;
					System.out.println(items[itemIndex]+" added to cart "+qty+" qunatity"+"\t cost of the item: "+costOfItem);
					
					
				} catch (ItemNotFoundException e) {
					System.out.println(e.getMessage());

				} catch (Exception e) {
					System.out.println("wrong format please enter qty in number");
					scan.nextLine();

				}

			}
			String input = scan.nextLine();
			if (input.equalsIgnoreCase("exit"))
			{
				System.out.println("Thanks for shopping with us :) good bye!!!");
				System.exit(0);
			}

		}
	}

}
