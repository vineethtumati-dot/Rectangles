package moma;

public class car {
     String brand;
     double price;
     
     
   void setvalue(String b,double p) {
	   brand=b;
	   price=p;
	   
   }
   
   void display() {
	   System.out.println("brand:" + brand +";  " + "price:"+ price);
   }
   public static void main(String[]args) {
	   car obj=new car();
	   obj.setvalue("suzuki",500000);
	   obj.display(); 
	   car obj1=new car();
   }
}
