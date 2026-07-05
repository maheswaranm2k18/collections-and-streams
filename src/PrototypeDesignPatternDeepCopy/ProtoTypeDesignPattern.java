package PrototypeDesignPatternDeepCopy;

public class ProtoTypeDesignPattern {
	public static void main(String args[]) throws CloneNotSupportedException{
		
//		Here the data will be come from previous object
		
//		CoffeeShop cs = new CoffeeShop();
//		cs.setShopName("PKP");
//		cs.loadStack();
//		System.out.println(cs);
//		
//		CoffeeShop cs1 = (CoffeeShop) cs.clone();
//		cs1.setShopName("SIET");
//		cs1.loadStack();
//		System.out.println(cs1);
		
		CoffeeShop cs = new CoffeeShop();
		cs.setShopName("PKP");
		cs.loadStack();
		
		
		CoffeeShop cs1 = (CoffeeShop) cs.clone();
		cs1.setShopName("SIET");
		
		cs1.getCoffeeType().remove(0);
		System.out.println(cs);
		System.out.println(cs1);
	}
}
