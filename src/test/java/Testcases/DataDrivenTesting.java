

	package Testcases;

	import static io.restassured.RestAssured.*;
	import static io.restassured.matcher.RestAssuredMatchers.*;
	import static org.hamcrest.Matchers.*;
	import java.util.Map;
    import org.apache.commons.math3.stat.descriptive.summary.Product;
     import org.testng.annotations.Test;

import Pojo.product;
import io.restassured.http.ContentType;
	import routes.Routes;



	public class DataDrivenTesting extends BaseClass
	{
		@Test(dataProvider="jsonDataProvider", dataProviderClass=Utils.Dataproviders.class)
		public void addNewProduct(Map<String, String> data)
		{
			String title = data.get("title");
			double price =Double.parseDouble(data.get("price"));
			String description = data.get("description");
			String category = data.get("category");
			String image = data.get("image");
			
			product Product = new product(title,price,description,category,image);
			int productid = given()
					.body(Product)
					.contentType(ContentType.JSON)
					
			.when()
				.post(Routes.PRODUCT_CREATE)
				
			.then()
				.statusCode(201)
				.body("id", notNullValue())
				.body("title", equalTo(Product))
				.extract().jsonPath().getInt("id");		//Get id from response
			
			System.out.println("Product id : "+productid);
		}

	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

