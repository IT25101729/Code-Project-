class Calculator{
  
   int add(int a, int b){
		return a+b;}
		
   int multiply(int a, int b){
        return a*b;}
	
   int squar(int a){
       return a*a;}
	  }
	  
  public class IT25101729Q5{
   public static void main(String []args){
   
   Calculator obj = new Calculator();
   int num1 = obj.multiply(3,4);
   int num2 = obj.multiply(5,7);
   int sum1 = obj.add(num1,num2);
   int result1 = obj.squar(sum1);
   
   int sum2 = obj.add(4,7);
   int squar1 = obj.squar(sum2);
   int sum3 = obj.add(8,3);
   int squar2 = obj.squar(sum3);
   int result2 = obj.add(squar1,squar2);
   
   System.out.println("Result of (3*4+5*7)^2 = " + result1);
   System.out.println("Result of (4+7)^2+(8+3)^2 = " + result2);
   }
  }