package Vehicles;

public class Minivan extends Vehicle
{
	private int slidingDoors;
	private boolean thirdRowFoldFlat;

	public Minivan(double city, double hwy, int seats, double cargo, int slidingDoors, boolean thirdRowFoldFlat)
	{
		super(city, hwy, seats, cargo);
		this.slidingDoors = slidingDoors;
		this.thirdRowFoldFlat = thirdRowFoldFlat;
	}
	public int getSlidingDoors()
	{
		return slidingDoors;
	}
	public boolean isThirdRowFoldFlat()
	{
		return thirdRowFoldFlat;
	}
	public String getVehicleType()
	{
		return "Minivan";
	}
	public String toString()
	{
		return super.toString() + ", Sliding Doors: " + slidingDoors + ", Fold-Flat 3rd Row: " + thirdRowFoldFlat;
	}
}