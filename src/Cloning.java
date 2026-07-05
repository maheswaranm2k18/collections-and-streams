public class Cloning  {

	public static void main(String[] args) throws CloneNotSupportedException {
		A obj = new A();
		obj.i=5;
		obj.j=6;
		
		//shallow copy
//		A obj1 = obj;
//		obj1.i=10;
//		System.out.println(obj);//actual behaviour 10 6  //expected behaviour 5 6
//		System.out.println(obj1);//actual behaviour 10 6 //expected behaviour 10 6
		
		
		//Deep copy
//		A obj1 = new A();
//		obj1.i=obj.i;
//		obj1.j=obj.j;
//		obj1.i=10;
//		System.out.println(obj);// 5 6
//		System.out.println(obj1);// 10 6
		
		A obj1 =  (A) obj.clone();
		System.out.println(obj);
		obj1.i =10;
		System.out.println(obj1);
	}

}

class A implements Cloneable{
	int i;
	int j;
	@Override
	public String toString() {
		return "A [i=" + i + ", j=" + j + "]";
	}
	
	@Override
	public Object clone() throws CloneNotSupportedException{
		return super.clone();
		
	}
}
