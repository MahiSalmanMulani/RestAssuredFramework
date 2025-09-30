package Utils;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

 String path=".\\src\\test\\resources\\Config.properties";	
	Properties properties;
	public ConfigReader() throws Exception
	{
	properties = new Properties();
	try(	FileInputStream fileinputstream = new FileInputStream(path))
	{
	properties.load(fileinputstream);	
	}
	catch(IOException e)
	{	
		e.printStackTrace();
		throw new Exception("File loading failed");
	}
	
	}
	public String getproperty(String key)
	{
		return properties.getProperty(key);
	}
	
	public int getintproperty(String key)
	{
		return Integer.parseInt( properties.getProperty(key));
	}
}
