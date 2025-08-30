package Polymorphism;
 import String.StringMethods;

  class MethodOverloadingPract extends StringMethods {
float avgMarks;

public void CalculateAvgMarks(float a, float b) {
	avgMarks= (a+b)/2;
	System.out.println("AVERAGE MARKS = "+avgMarks);
}

public void CalculateAvgMarks(float a, float b, float c) {
	avgMarks = (a+b+c)/3;
	System.out.println("AVERAGE MARKS = "+avgMarks);
}
public void CalculateAvgMarks(float a, float b, float c, float d) {
	avgMarks = (a+b+c+d)/4;
	System.out.println("AVERAGE MARKS = "+avgMarks);
}

public void CalculateAvgMarks(float a, float b, float c, float d, float e) {
	avgMarks = (a+b+c+d+e)/5;
	System.out.println("AVERAGE MARKS = "+avgMarks);
}

public  void Contains_Method(String s) {
	System.out.println("This is the overridden method.");
}
}
