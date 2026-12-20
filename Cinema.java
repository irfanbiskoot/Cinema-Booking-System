//class definition
public class Cinema
{
    private int location;
    private double time;
    private Customer cus;
    
    //normal constructor
    public Cinema(int l,double t,Customer c)
    {
        location = this.location;
        time = t;
        cus = c;
    }
    
    public String movieLocation()
    {
        if(getLocation() == 1)
            return "GSC AEON Bandaraya Melaka";
        else if(getLocation() == 2)
            return "GSC Dataran Pahlawan Melaka";
        else if(getLocation() == 3)
            return "MBO Elementx Mall Melaka";
        else
            return "Location is not available to choose from";
    }
    public String timeChecker()
    {
        if(getTime() >= 08.00 && getTime() <= 11.59)
            return "AM";
        else if(getTime() >= 12.00 && getTime() <= 23.59)
            return "PM";
        else
            return "Invalid time to watch. Cinema is closed";
    }
    
    //accessor method
    public String getCustomerName()
    {
        return cus.getName();
    }
    public int getCustomerAge()
    {
        return cus.getAge();
    }
    public char getCustomerGender()
    {
        return cus.getGender();
    }
    public char getCustomerGenre()
    {
        return cus.getGenre();
    }
    public int getLocation()
    {
        return location;
    }
    public double getTime()
    {
        return time;
    }
      
    //display method
    public String toString()
    {
        return cus.toString() + "\n" +"Location of Movie : " + movieLocation() + "\n" +
        "Time of Watching : " + getTime() + " " + timeChecker();
    }
}