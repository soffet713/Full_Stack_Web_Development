package com.coffeshop.menu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CoffeeShopMenuApplication {

	public static void main(String[] args) {
		SpringApplication.run(CoffeeShopMenuApplication.class, args);

		/*
		Product espresso = new Product(1, "Espresso", 2.99);
		Product houseDripCoffee = new Product(2, "House Drip Coffee", 3.00);
		Product cafeLatte = new Product(3, "Café Latte", 5.50);
		Product cappuccino = new Product(4, "Cappuccino", 5.00);
		Product mocha = new Product(5, "Mocha", 6.50);
		Product coldBrew = new Product(6, "Cold Brew", 6.00);
		Product matchaLatte = new Product(7, "Matcha Latte", 5.75);
		Product chaiLatte = new Product(8, "Chai Latte", 5.25);
		Product hotChocolate = new Product(9, "Hot Chocolate", 4.00);
		Product seasonalSmoothie = new Product(10, "Seasonal Smoothie", 6.25);

		Product croissant = new Product(11, "Croissant", 3.49);
		Product blueberryMuffin = new Product(12, "Blueberry Muffin", 3.75);
		Product cinnamonScone = new Product(13, "Cinnamon Scone", 4.25);
		Product avocadoToast = new Product(14, "Avocado Toast", 9.00);
		Product breakfastSandwich = new Product(15, "Breakfast Sandwich", 8.00);
		Product grilledChickenPanini = new Product(16, "Grilled Chicken Panini", 7.50);
		Product turkeyBrieSandwich = new Product(17, "Turkey & Brie Sandwich", 7.75);
		Product veggieWrap = new Product(18, "Veggie Wrap", 7.00);
		Product soupOfTheDay = new Product(19, "Soup of the Day", 6.00);
		Product greekYogurtParfait = new Product(20, "Greek Yogurt Parfait", 5.50);

		Product[] drinkItems = {espresso, houseDripCoffee,cafeLatte,cappuccino,mocha,coldBrew,matchaLatte,chaiLatte,
								hotChocolate,seasonalSmoothie};
		Product[] foodItems = {croissant,blueberryMuffin,cinnamonScone,avocadoToast,breakfastSandwich,
								grilledChickenPanini,turkeyBrieSandwich,veggieWrap,soupOfTheDay,greekYogurtParfait};

		for (Product drink : drinkItems) {
			System.out.printf("Product ID: %s, Name: %s, Price: $%.2f%n",drink.getId(),drink.getName(),
					drink.getPrice());
		}

		for (Product food : foodItems) {
			System.out.printf("Product ID: %s, Name: %s, Price: $%.2f%n",food.getId(),food.getName(),
					food.getPrice());
		}
		 */
	}

}
