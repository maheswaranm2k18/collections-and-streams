package BuilderDesignPattern;

public class Manufacturer {
	public static Mobile createCompleteObject()
	{
		MobileBuilder mobBuilder = new MobileConcreteBuilder();
		return mobBuilder.buildMobile();
	}

}
