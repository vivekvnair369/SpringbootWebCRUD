package crud;

public class Student
{
    int adno;
    String name;
    String address;

    public Student(int adno, String name, String address)
    {
        this.adno = adno;
        this.name = name;
        this.address = address;
    }

    public int getAdno()
    {
        return adno;
    }

    public String getName()
    {
        return name;
    }

    public String getAddress()
    {
        return address;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setAddress(String address)
    {
        this.address = address;
    }
}
