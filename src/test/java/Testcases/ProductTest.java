package Testcases;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.List;

import org.apache.commons.math3.stat.descriptive.summary.Product;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pojo.product;
import Utils.ConfigReader;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payload;
import routes.Routes;



public class ProductTest extends BaseClass
{
	//To get all product details
	
	@Test
	public void getAllProducts()
	{
		given()		//prerequisit
		
		.when() 	//
			//.get("https://fakestoreapi.com//products")
			.get(Routes.GET_ALL_PRODUCTS)
		
		.then()
			.statusCode(200)
			.log().all();
	}
	
	//To get specific product by its id
	@Test
	
	public void getProductById() throws Exception
	{
		ConfigReader configReader = new ConfigReader();
		
		int productid = configReader.getintproperty("productId");
		
		given()
			.pathParam("id", productid)
		
		.when()
			.get(Routes.GET_PRODUCT_BY_ID)
			
		.then()
			.statusCode(200)
			.log().all();
	}
	
	//Get Product with some limit
	@Test
	
	public void getLimitedProduct()
	{
		given()
			.pathParam("limit", 3)
			
		.when()
			.get(Routes.GET_PRODUCT_WITH_LIMIT)
			
		.then()
			.statusCode(200)
			.log().all();
	}
	
	//Get products in descending order
	@Test
	
	public void getSortedProductDesc()
	{
		Response response = given()
				.pathParam("order", "desc")
				
		.when()
			.get(Routes.GET_PRODUCT_BY_SORT);
		
		List<Integer> productIds = response.jsonPath().getList("id", Integer.class);
		
		isSortedDescending(productIds);
		
		Assert.assertEquals(isSortedDescending(productIds), true);
	}
	

	//Get products in Ascending order
	@Test
	
	public void getSortedProductAsc()
	{
		Response response = given()
				.pathParam("order", "asc")
				
		.when()
			.get(Routes.GET_PRODUCT_BY_SORT);
		
		List<Integer> productIds = response.jsonPath().getList("id", Integer.class);
		
		isSortedAscending(productIds);
		
		Assert.assertEquals(isSortedAscending(productIds), true);
	}
	
	//Get all categories
	
	

	//Get product with specific catagory
		@Test
		
		public void getProductByCategory()
		{
			given()
				.pathParam("category", "electronics")
				
			.when()
				.get(Routes.GET_PRODUCT_WITH_CATAGORIES)

			.then()
				.statusCode(200)
				.body("category", everyItem(equalTo("electrinics")))
				.log().all();
		}
		
		//Create new product
		@Test
		
		public void createNewProduct()
		{ 
			product product =Payload.productpayload();		//To create some random data
			
			//String title = product.getTitle();
			
			given()
				.body(product)
				.contentType(ContentType.JSON)
				
			.when()
				.post(Routes.PRODUCT_CREATE)
				
			.then()
				.statusCode(201)
				.body("id", notNullValue())
				.body("title", equalTo(product.getTitle()))
				.log().all();
		}
		
		//Update product
		@Test
		
		public void updateProduct() throws Exception
		{
			product updatedProduct = Payload.productpayload();	//To create some random data
			ConfigReader configreader = new ConfigReader();
			int productId = configreader.getintproperty("productId");
			
			//String tilte =product.getTitle();
			
			given()
				.body(updatedProduct)
				.contentType(ContentType.JSON)
				.pathParam("id", productId)
				
			.when()
				.put(Routes.PRODUCT_UPDATE)
			
			.then()
				.statusCode(200)
				.body("title", equalTo(updatedProduct.getTitle()))
				.log().all();
		}
		
		//Delete product
		@Test
		
		public void deleteProduct() throws Exception
		{
			ConfigReader configreader = new ConfigReader();
			int productId = configreader.getintproperty("productId");
			
			given()
				.pathParam("id", productId)
				
			.when()
				.delete(Routes.PRODUCT_DELETE)
				
			.then()
				.statusCode(200)
				.log().all();		
		}
		
		@Test
	public void Getallcategories()
	{
		 given()
		
		.when()
		 .get(Routes.GET_ALL_CATAGORIES)
		
		.then()
		  .statusCode(200)
		  .log().all();
		
		
		
	}
	}
	



	