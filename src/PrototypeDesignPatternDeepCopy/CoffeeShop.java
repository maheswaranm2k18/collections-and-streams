package PrototypeDesignPatternDeepCopy;

import java.util.ArrayList;
import java.util.List;

public class CoffeeShop implements Cloneable{

	String shopName;
	List<Coffee> coffeeType = new ArrayList<>();
	public String getShopName() {
		return shopName;
	}
	public void setShopName(String shopName) {
		this.shopName = shopName;
	}
	public List<Coffee> getCoffeeType() {
		return coffeeType;
	}
	public void setCoffeeType(List<Coffee> coffeeType) {
		this.coffeeType = coffeeType;
	}
	@Override
	public String toString() {
		return "CoffeeShop [shopName=" + shopName + ", coffeeType=" + coffeeType + "]";
	}
	public void loadStack(){
		for(int i = 0; i <= 2; i++){
			Coffee c = new Coffee();
			c.setCoffeeId(i);
			c.setCoffeeName("CoffeeName : "+i);
			getCoffeeType().add(c);
		}
	}
	@Override
	protected CoffeeShop clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		CoffeeShop cShop = new CoffeeShop();
		for(Coffee c : this.getCoffeeType()){
			cShop.getCoffeeType().add(c);
		}
		return cShop;
	}
}
