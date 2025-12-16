package inheritance;

public class Vehicle {
	private String make;
	private String model;
	private final String UNKNOWNMAKE = "Unknown Make";
	private final String UNKNOWNMODEL = "Unknown Model";
	
	public Vehicle() {
		setMake(UNKNOWNMAKE);
		setModel(UNKNOWNMODEL);
		
	}
	
	public Vehicle(String make, String model) {
		setMake(make);
		setModel(model);
	}
	
	public String getMake() {
		return make;
	}

	public String getModel() {
		return model;
	}
	
	public void setMake(String make) {
		if (make == null || make.equals("")) {
			this.make = UNKNOWNMAKE;
		}
		else {
			this.make = make;
		}
	}
	
	public void setModel(String model) {
		if (model == null || model.equals("")) {
			this.model = UNKNOWNMODEL;
		}
		else {
			this.model = model;
		}
	}
	
	public void displayInfo() {
		System.out.println("Make: " + make + ", Model: " + model);
	}
	
	
}
