package inheritance;

public class Car extends Vehicle {
	private String fuelType;
	private final String UNKNOWNFUELTYPE = "Unknown Fuel Type";
	
	public Car() {
		super();
		setFuelType(UNKNOWNFUELTYPE);
	}

	public Car(String make, String model, String fuelType) {
		super(make, model);
		setFuelType(fuelType);
	}
	
	public String getFuelType() {
		return fuelType;
	}
	
	public void setFuelType(String fuelType) {
		if(fuelType == null || fuelType.equals("")) {
			this.fuelType = UNKNOWNFUELTYPE;
		}
		else {
			this.fuelType = fuelType;
		}
	}
	
	@Override
	public void displayInfo() {
		super.displayInfo();
		System.out.println("Fuel Type: " + fuelType);
	}

}
