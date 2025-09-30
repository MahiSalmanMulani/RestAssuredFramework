package payloads;

import java.util.Random;

import org.apache.commons.math3.stat.descriptive.summary.Product;

import com.github.javafaker.Faker;

import Pojo.product;

public class Payload {

// we need to create random data	
	
	
	
	// create data
	
	
	//String title;
	// double price;
	// String description;
	// String image;
	 //String category;
private static String categories[] = {"electronics","clothing","furniture","beauty","books","groceries"};

	public static product productpayload()
	{
		Random random = new Random();
		Faker faker = new Faker();
		String name =faker.commerce().productName();
		double price = Double.parseDouble(faker.commerce().price());
		String description = faker.lorem().sentence();
		String imageUrl = "https://i.pravtar.co";
		String category = categories[random.nextInt(categories.length)];
		product Product = new product(name,price,description,imageUrl,category);
		return Product;
		
		
	}
	
	

	
	
	
	
	
	
	
	
	
	
	
	
}
