package TestNGExamples;

import org.testng.annotations.Test;

public class DemoClassForGroups {
	
	@Test(groups = "st")
	public void demoMethod1()
	{
		System.out.println("this from group st Method1");
	}

	@Test(groups = "st")
	public void demoMethod2()
	{
		System.out.println("this from group st Method2");
	}
	
	@Test(groups = "rt")
	public void demoMethod3()
	{
		System.out.println("this from group rt Method3");
	}
	
	@Test(groups = {"rt","st"})
	public void demoMethod4()
	{
		System.out.println("this from group rt Method4");
	}

}

