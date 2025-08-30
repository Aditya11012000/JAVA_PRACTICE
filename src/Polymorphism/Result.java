package Polymorphism;

public class Result extends MethodOverloadingPract {

	public static void main(String[] args) {
		MethodOverloadingPract m= new MethodOverloadingPract();
		
		m.CalculateAvgMarks(58, 47);
		
		m.CalculateAvgMarks(25,50, 80);
		
		m.CalculateAvgMarks(65, 55, 98, 99);
		m.Contains_Method("jsjhshsh");
		
	}

}
