package datadriventesting;

import org.testng.annotations.Test;
public class ReadRuntimeParameterTest {

	/*
	 * public static void main(String[] args) { System.out.println(args.length);
	 * 
	 * for (String var : args) { System.out.println(var); }
	 * 
	 * }
	 */
	
	@Test
    public void runtimeParameterTest() {
        // Read parameters passed via -Dkey=value at runtime
		String BROWSER=System.getProperty("browser");
		String URL=System.getProperty("url");
		String USERNAME=System.getProperty("username");
		String PASSWORD=System.getProperty("password");
		
		System.out.println("Env-Data=>BROWSER=>"+BROWSER);
		System.out.println("Env-Data=>URL=>"+URL);
		System.out.println("Env-Data=>USERNAME=>"+USERNAME);
		System.out.println("Env-Data=>PASSWORD=>"+PASSWORD);
		
		
	}
	
}
