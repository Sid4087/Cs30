package Vehicles;

public class Truck extends Vehicle
{
	private double towingCapacity;
	private double bedLength;

	public Truck(double city, double hwy, int seats, double cargo, double towingCapacity, double bedLength)
	{
		super(city, hwy, seats, cargo);
		this.towingCapacity = towingCapacity;
		this.bedLength = bedLength;
	}
	public double getTowingCapacity()
	{
		return towingCapacity;
	}
	public double getBedLength()
	{
		return bedLength;
	}
	public String getVehicleType()
	{
		return "Truck";
	}
	public String toString()
	{
		return super.toString() + ", Towing: " + towingCapacity + " kg, Bed Length: " + bedLength + " m";
	}
}