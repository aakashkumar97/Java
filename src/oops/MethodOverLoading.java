package oops;

public class MethodOverLoading {
	
	public void getTrainDetails(int trainNumber)
	{
		System.out.println("train details according to trainnumber");
	}
	public void getTrainDetails(String trainName)
	{
		System.out.println("train details according to trainName");
	}
	public void getTrainDetails(String fromstn, String tostn)
	{
		System.out.println("train details according to from stn to stn");
	}
	public static void main(String[] args)
	{
		MethodOverLoading ob = new MethodOverLoading();
		ob.getTrainDetails(12345);
	}

}
