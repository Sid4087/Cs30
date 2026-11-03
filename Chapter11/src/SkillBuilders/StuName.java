package SkillBuilders;

public class StuName 
{
    private String firstName;
    private String lastName;

    public StuName(String firstName, String lastName) 
    {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() 
    {
        return firstName;
    }

    public String getLastName() 
    {
        return lastName;
    }

    @Override
    public String toString() 
    {
        return firstName + " " + lastName;
    }
}