package javacollection;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.UnaryOperator;

public class Map1 {

	public static void main(String[] args) {
		
		
		//we ara able to insert n no.of null values
		//but only one null key allowed
		Map<Integer, String> map = new HashMap<>();
		map.put(1, "Hi");
		map.put(2, "Hello");
		map.put(3, "How");
		map.put(4, "are");
		map.put(5, "You");
		System.out.println("Map " + map);

		// same key we can assign value, only last value stored in map
		Map<Integer, String> map1 = new HashMap<>();
		map1.put(1, "Hi");
		map1.put(1, "Hello");
		map1.put(1, "How");
		map1.put(1, "are");
		map1.put(1, "You");
		System.out.println("Dupicate key " + map1);

		Map<Integer, String> map2 = new HashMap<>();
		map2.put(3, "Hi");
		map2.put(3, "Hello");
		map2.put(4, "How");
		map2.put(5, "are");
		map2.put(6, "You");
		Map<Integer, String> map3 = new HashMap<>();
		map3.put(1, "Ram");
		map3.put(2, "Raj");
		map3.putAll(map2);
		System.out.println("PutAll method in map " + map3);

//		putIfAbsent it will add different key value pairs only
		Map<Integer, String> map4 = new HashMap<>();
		map4.put(2, "Surya");
		map4.put(3, "Rajini");
		System.out.println("PutifAbsent method before use : " + map4);
		map4.putIfAbsent(1, "Hello");
		System.out.println("PutifAbsent method after use : " + map4);

//		Here we use same key so new data will not be added
		Map<Integer, String> map5 = new HashMap<>();
		map5.put(3, "Hi");
		map5.put(2, "Hello");
		System.out.println("PutifAbsent method before use : " + map5);
		map5.put(3, "Hi");
		map5.putIfAbsent(4, "Hello");
		map5.putIfAbsent(4, "you");
		System.out.println("PutifAbsent method after use : " + map5);
		
		//here new value added once after it will not change
		map5 = new HashMap<>();
		map5.put(3, "Hi");
		map5.put(2, "Hello");
		System.out.println("PutifAbsent method before use : " + map5);
		map5.putIfAbsent(4, "Hello");
		map5.putIfAbsent(4, "you");
		System.out.println("PutifAbsent method after use : " + map5);
		
        /* Remove based on key */
		Map<Integer, String> map6 = new HashMap<>();
		map6.put(3, "Hi");
		map6.put(2, "Hello");
		map6.put(4, "Hi");
		map6.put(5, "Hello");
		map6.remove(5);
		System.out.println("Remove method after use : " + map6);
		
		/* Remove based on key value pair */
		Map<Integer, String> map7 = new HashMap<>();
		map7.put(3, "Hi");
		map7.put(5, "Help");
		map7.put(5, "Hi");
		map7.put(5, "Hello");
		map7.remove(5, "Hello");
		System.out.println("Remove method based on key and value pair after use : " + map7);

		/* Return the key */
		Map<Integer, String> map8 = new HashMap<>();
		map8.put(3, "Hi");
		map8.put(5, "Help");
		map8.put(5, "Hi");
		map8.put(5, "Hello");
		System.out.println("Key set method return key without having duplicate : " + map8.keySet());

		/* Return the key and value */
		Map<Integer, String> map9 = new HashMap<>();
		map9.put(3, "Hi");
		map9.put(5, "Help");
		map9.put(5, "Hi");
		map9.put(5, "Hello");
		System.out.println("EntrySet method return key and values without having duplicate based on key it will work : "
				+ map9.entrySet());

		Map<Integer, String> map10 = new HashMap<>();
		map10.put(3, "Love");
		map10.put(5, "Help");
		map10.put(5, "Hi");
		map10.put(5, "Hello");
		map10.compute(3, (key, val) -> val.concat(" You"));
		System.out.println("Compute method add the values based on given key : " + map10);

		Map<String, Integer> map11 = new HashMap<>();
		map11.put("Love", 10);
		map11.put("Help", 20);
		map11.put("Hi", 30);
		map11.put("Hello", 40);
		map11.compute("Love", (key, val) -> (val == null) ? 1 : val + 90);
		System.out.println("Compute method add the values based on given key : " + map11);

//		NULL pointer exception
//		Map<String, Integer> map12 = new HashMap<>();
//		map12.put("Love",10);
//		map12.put("Help",20);
//		map12.put("Hi",30);
//		map12.put("Hello",40);
//		try { 
//			  
//            // remap the values using compute() method 
//            // passing null value will throw exception 
//			map12.compute(null, (key, value) 
//                                  -> value + 3); 
//            System.out.println("New Map: " + map12); 
//        } 
//        catch (NullPointerException e) { 
//  
//            System.out.println("Exception: " + e); 
//        } 
//		System.out.println("Compute method add the values based on given key : "+map12);

		Map<Integer, String> map13 = new HashMap<>();
		map13.put(10, "Aman");
		map13.put(20, "Suraj");
		map13.put(30, "Harsh");
		System.out.println("ComputeIfAbsent method before use : " + map13);
		map13.computeIfAbsent(40, k -> "Ram");
		System.out.println("ComputeIfAbsent method after use : " + map13);

		Map<String, Integer> map14 = new HashMap<>();
		map14.put("Love", 10);
		map14.put("Help", 20);
		map14.put("Hi", 30);
		map14.put("Hello", 40);
		map14.computeIfPresent("Love", (key, val) -> (val == null) ? 1 : val + 90);
		System.out.println("computeIfPresent method add the values based on given key : " + map14);

		Map<String, String> map15 = new HashMap<>();
		map15.put("Love", "10");
		map15.put("Help", "20");
		map15.put("Hi", "30");
		map15.put("Hello", "40");
		map15.computeIfPresent("Love", (key, val) -> (val == null) ? "1" : val.replace("10", "100"));
		System.out.println("computeIfPresent method add the values based on given key : " + map15);

		//Contains method will returns boolean value
		Map<String, String> map16 = new HashMap<>();
		map16.put("Love", "10");
		map16.put("Help", "20");
		map16.put("Hi", "30");
		map16.put("Hello", "40");
		System.out.println("Check whether the key is present or not " + map16.containsKey("Hi"));

		Map<String, String> map17 = new HashMap<>();
		map17.put("Love", "10");
		map17.put("Help", "20");
		map17.put("Hi", "30");
		map17.put("Hello", "40");
		System.out.println("Check whether the key is present or not " + map17.containsValue("10"));

		Map<String, String> map18 = new HashMap<>();
		map18.put("Love", "10");
		map18.put("Help", "20");
//		map18.put("Hi","30");
//		map18.put("Hello","40");
		System.out.println("check whether the obj of both maps are equal or not" + map18.equals(map17));

		Map<Integer, String> map19 = new HashMap<>();
		map19.put(10, "Welcome");
		map19.put(20, "to");
		map19.put(30, "Map Interface");

		BiConsumer<Integer, String> action = new MyBiconsumer();
		map19.forEach(action);
		
		Map<Integer, String> map20 = new HashMap<>();
		map20.put(10, "Welcome");
		map20.put(20, "to");
		map20.put(30, "Map Interface");
		System.out.println("Based on key it will return value "+map20.get(10));
		System.out.println("If key is not present it will print default value "+map20.getOrDefault(40, "The key is not present"));

		Map<Integer, String> map21 = new HashMap<>();
		map21.put(10, "Welcome");
		map21.put(20, "to");
		map21.put(30, "Map Interface");
		System.out.println("Return the hashcode of map "+map21.hashCode());
		
		Map<Integer, String> map22 = new HashMap<>();
		map22.put(10, "Welcome");
		map22.put(20, "to");
		map22.put(30, "Map Interface");
		if(map22.isEmpty()) {
			System.out.println("Map is Empty");
		} else {
			System.out.println("Map is not Empty");
		}
		
		Map<Integer, String> map23 = new HashMap<>();
		map23.put(10, "Welcome");
		map23.put(20, "to");
		map23.put(30, "Map Interface");
		System.out.println("Map size: "+map23.size());
		
		Map<Integer, String> map24 = new HashMap<>();
		map24.put(10, "Welcome");
		map24.put(20, "to");
//		map24.put(30, "Map Interface");
		map24.put(40, "Map Interface");
		
		Map<Integer, String> map25 = new HashMap<>();
		map25.put(10, "Java");
		map25.put(20, "Java1");
		map25.put(30, "Java2");
		
		map25.forEach(
				(key, value) -> map24.merge(key, value, (v1,v2) -> v1.equalsIgnoreCase(v2)? v1: v1+","+v2 )
				);
//		map25.forEach(
//				(key, value) -> map24.merge(key, value, (v1,v2) -> v1+","+v2)
//				);
		System.out.println("Merge method "+map24);
		
		/* Replace the particular key */
		Map<Integer, String> map26 = new HashMap<>();
		map26.put(10, "Java");
		map26.put(20, "Java1");
		map26.put(30, "Java2");
		map26.replace(10, "Python");
		System.out.println("Replace the value in particular key "+map26);
		
		/* Replace the old value into new value */
		Map<Integer, String> map27 = new HashMap<>();
		map27.put(10, "Java");
		map27.put(20, "Java1");
		map27.put(30, "Java2");
		map27.replace(10, "Java", "C");
		System.out.println("Replace the old value into new value "+map27);
		
		/* Replaceall the values */
		Map<Integer, String> map28 = new HashMap<>();
		map28.put(10, "Java");
		map28.put(20, "Java1");
		map28.put(30, "Java2");
		map28.replaceAll((i,j) -> j.concat(j));
		System.out.println("Replace all method "+map28);
		
		/* Return the value of map*/
		Map<Integer, String> map29 = new HashMap<>();
		map29.put(10, "Java");
		map29.put(20, "Java1");
		map29.put(30, "Java2");
		System.out.println("Return only value "+map29.values());
	}
}

class MyBiconsumer implements BiConsumer<Integer, String> {

	@Override
	public void accept(Integer t, String u) {
		System.out.print("Key is : "+t );
		System.out.print(" \tValue is : "+u);
		System.out.println();
		if("to".equals(u)) {
			System.out.println("equal check");
		}
	}
}

