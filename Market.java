package logicalstatements;

import java.util.Scanner;

public class Market {
	static double vegPrice = 0;
	static double fruitPrice = 0;
	static Scanner sc = new Scanner(System.in);

	void vegetables() {
		System.out.println("---Vegetables Category---");
		System.out.println("1.Tomato");
		System.out.println("2.Vankay");
		System.out.println("3.Dosakay");
		System.out.println("4.Sorakay");
		System.out.println("5.Carrot");
		System.out.println("6.Potato");
		System.out.println("7.Dondakay");
		System.out.println("8.Bendakay");
		System.out.println("Choose the item you want:");
		switch (sc.nextInt()) {
		case 1 -> {
			double price = 25;
			System.out.println("Tomato " + price + " per KG");
			vegPrice += price;
		}
		case 2 -> {
			double price = 30;
			System.out.println("Vankay " + price + " per KG");
			vegPrice += price;
		}
		case 3 -> {
			double price = 22;
			System.out.println("Dosakay " + price + " per KG");
			vegPrice += price;
		}
		case 4 -> {
			double price = 32;
			System.out.println("Sorakay " + price + " per KG");
			vegPrice += price;
		}
		case 5 -> {
			double price = 50;
			System.out.println("Carrot " + price + " per KG");
			vegPrice += price;
		}
		case 6 -> {
			double price = 45;
			System.out.println("Potato " + price + " per KG");
			vegPrice += price;
		}
		case 7 -> {
			double price = 36;
			System.out.println("Dondakay " + price + " per KG");
			vegPrice += price;
		}
		case 8 -> {
			double price = 43;
			System.out.println("Bendakay " + price + " per KG");
			vegPrice += price;
		}
		default -> System.out.println("Vegetable not available");
		}

	}

	void fruits() {
		System.out.println("---Fruit Category---");
		System.out.println("1.Apple");
		System.out.println("2.Mango");
		System.out.println("3.Guava");
		System.out.println("4.Pine Apple");
		System.out.println("5.Cherry");
		System.out.println("6.kiwi");
		System.out.println("7.Grapes");
		System.out.println("8.Banana");
		System.out.println("Choose the item you want:");
		switch (sc.nextInt()) {
		case 1 -> {
			double price = 99;
			System.out.println("Apple " + price + " per");
			fruitPrice += price;
		}
		case 2 -> {
			double price = 54;
			System.out.println("Mango " + price + " per KG");
			fruitPrice += price;
		}
		case 3 -> {
			double price = 49;
			System.out.println("Guava " + price + " per KG");
			fruitPrice += price;
		}
		case 4 -> {
			double price = 100;
			System.out.println("Pine Apple " + price + " per Piece");
			fruitPrice += price;
		}
		case 5 -> {
			double price = 102;
			System.out.println("Cherry " + price + " per KG");
			fruitPrice += price;
		}
		case 6 -> {
			double price = 96;
			System.out.println("kiwi " + price + " per KG");
			fruitPrice += price;
		}
		case 7 -> {
			double price = 44;
			System.out.println("Grapes " + price + " per KG");
			fruitPrice += price;
		}
		case 8 -> {
			double price = 56;
			System.out.println("Banana " + price + " per Dozen");
			fruitPrice += price;
		}
		default -> System.out.println("Vegetable not available");
		}

	}

	public static void main(String[] args) {
		Market m = new Market();
		do {
			System.out.println("---Pradeep Super Market---");
			System.out.println("1.Vegetables");
			System.out.println("2.Friuts");
			System.out.println("Choose any Category :");
			int firstChoice = sc.nextInt();
			switch (firstChoice) {
			// veg section
			case 1 -> {
				do {
					m.vegetables();
					System.out.println("Do You Want to Buy more vegetables(y/n)?");
				} while (sc.next().equalsIgnoreCase("y"));
			}
//		fruit section
			case 2 -> {
				do {
					m.fruits();
					System.out.println("Do You Want to Buy more Fruits(y/n)?");
				} while (sc.next().equalsIgnoreCase("y"));
			}
			default -> System.out.println("Invalid choice reyyy!");
			}
			System.out.println("Do You Want to Buy more (y/n)?");
		} while (sc.next().equalsIgnoreCase("y"));
		System.out.println("Total Vegetable Price :" + vegPrice);
		System.out.println("Total Friut Price :" + vegPrice);
		double totalPrice = vegPrice + vegPrice;
		System.err.println("Total Price :" + totalPrice);

	}

}
