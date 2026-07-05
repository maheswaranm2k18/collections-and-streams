package BuilderDesignPattern;

public class MobileConcreteBuilder extends MobileBuilder{

	@Override
	public void createMemory() {
		// TODO Auto-generated method stub
		getMobile().setMemory("32 GB");
		System.out.println("Memory created and installed");
	}

	@Override
	public void createBattery() {
		// TODO Auto-generated method stub
		getMobile().setBattery("4500 mAh");
		System.out.println("Battery created and installed");
	}

	@Override
	public void createWireless() {
		// TODO Auto-generated method stub
		getMobile().setWireless("Bluetooth and wifi");
		System.out.println("Created wireless features and installed");
	}

	@Override
	public void createScreen() {
		// TODO Auto-generated method stub
		getMobile().setScreen("Amoled");
		System.out.println("Screen created and installed");

	}

	@Override
	public void createMetalCase() {
		// TODO Auto-generated method stub
		getMobile().setMetalCase("Aluminium");
		System.out.println("Metal case created and pluged every thing in it");
	}

}
