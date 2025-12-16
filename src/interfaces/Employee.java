package interfaces;

public class Employee implements Payable {
	private double hoursWorked;
	private double hourlyRate;
	private final double UNKNOWNHOURSWORKED = 0.0;
	private final double UNKNOWNHOURLYRATE = 0.0;

	public Employee() {
		setHoursWorked(UNKNOWNHOURSWORKED);
		setHourlyRate(UNKNOWNHOURLYRATE);
	}
	
	public Employee(double hoursWorked, double hourlyRate) {
		setHoursWorked(hoursWorked);
		setHourlyRate(hourlyRate);
	}
	
	public double getHoursWorked() {
		return hoursWorked;
	}
	
	public double getHourlyRate() {
		return hourlyRate;
	}
	
	public void setHoursWorked(double hoursWorked) {
		if (hoursWorked < 0){
			this.hoursWorked = UNKNOWNHOURSWORKED;
		}
		else {
			this.hoursWorked = hoursWorked;
		}
	}
	
	public void setHourlyRate(double hourlyRate) {
		if (hourlyRate < 0){
			this.hourlyRate = UNKNOWNHOURLYRATE;
		}
		else {
			this.hourlyRate = hourlyRate;
		}
	}

	@Override
	public double calculatePayment() {
		return hoursWorked * hourlyRate;
	}

}
