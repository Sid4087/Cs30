package Vehicles;

public class Car extends Vehicle
{
	private int doors;
	private boolean hasSunroof;

	public Car(double city, double hwy, int seats, double cargo, int doors, boolean hasSunroof)
	{
		super(city, hwy, seats, cargo);
		this.doors = doors;
		this.hasSunroof = hasSunroof;
	}
	public int getDoors()
	{
		return doors;
	}
	public boolean hasSunroof()
	{
		return hasSunroof;
	}
	public String getVehicleType()
	{
		return "Car";
	}
	public String toString()
	{
		return super.toString() + ", Doors: " + doors + ", Sunroof: " + hasSunroof;
	}
}