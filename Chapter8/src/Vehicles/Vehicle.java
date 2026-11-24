package Vehicles;

public abstract class Vehicle
{
	protected double fuelEconomyCity;
	protected double fuelEconomyHwy;
	protected int seatingCapacity;
	protected double cargoVolume;

	public Vehicle(double city, double hwy, int seats, double cargo)
	{
		fuelEconomyCity = city;
		fuelEconomyHwy = hwy;
		seatingCapacity = seats;
		cargoVolume = cargo;
	}
	public double getFuelEconomyCity()
	{
		return fuelEconomyCity;
	}
	public double getFuelEconomyHwy()
	{
		return fuelEconomyHwy;
	}
	public int getSeatingCapacity()
	{
		return seatingCapacity;
	}
	public double getCargoVolume()
	{
		return cargoVolume;
	}
	public abstract String getVehicleType();
	
	public String toString()
	{
		return getVehicleType() + " - City: " + fuelEconomyCity + " L/100km, Hwy: "
			+ fuelEconomyHwy + " L/100km, Seats: " + seatingCapacity
			+ ", Cargo: " + cargoVolume + " L";
	}
}