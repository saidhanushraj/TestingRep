package datadriventesting;

public class AlphaNumericRandomNum {

	public static void main(String[] args) {
		String alphanum="abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
		
		StringBuilder stb=new StringBuilder();
		int n=10;
		
		for(int i=0;i<n;i++)
		{
			//generate a random num b/w 0 to alphanum variable length
			int index=(int)(alphanum.length()*Math.random());
			
			//add character one by one in end of stb
			stb.append(alphanum.charAt(index));
		}
		System.out.println(stb);
	}
	

}
