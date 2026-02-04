package amazonlcart;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class Util {
	
	
	public  void readTextData() throws IOException {
		BufferedReader br = new BufferedReader(new FileReader(".\\readFile.txt"));
		
		String str;
		
		while((str =br.readLine())!=null) {
			System.out.println(str);
			
			String[] data= str.split(",");
			System.out.println(data);
		}
	}
	
	public  void readPropertiesData() throws IOException {
		Properties prop = new Properties();
		prop.load(new FileReader(".//readFile.properties"));
		System.out.println(prop.get("userName")); 
	}
	


	
}
