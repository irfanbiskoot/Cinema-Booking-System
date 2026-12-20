//class definition - superclass
public abstract class Customer
{
    private String name;
    private int age;
    private char gender;
    private int ticket; //- inherit
    private char customerType;
    private boolean membership;
    private char genre;
    
    //normal constructor
    public Customer(String n,int a,char g,int tct,char cT,boolean mbr, char gr)
    {
        name = n;
        age = a;
        gender = g;
        ticket = tct;
        customerType = cT;
        membership = mbr;
        genre = gr;
    }
    
    //accessor method
    public String getName()
    {
        return name;
    }
    public int getAge()
    {
        return age;
    }
    public char getGender()
    {
        return gender;
    }
    public int getTicket()
    {
        return ticket;
    }
    public char getCustomerType()
    {
        return customerType;
    }
    public boolean getMembership()
    {
        return membership;
    }
    public char getGenre()
    {
        return genre;
    }
    
    //processor method - general formula
    public abstract  double discoutApplied();
    
    //print and check status customer
    public String statusCustomer()
    {
        if(getCustomerType() == 'R' || getCustomerType() == 'r')
        return "Regular";
        else if(getCustomerType() == 'S' || getCustomerType() == 's')
        return "Student";
        else
        return "Invalid status";
    }
    public String customerGender()
    {
        if(getGender() == 'M' || getGender() == 'm')
        return "Male";
        else if(getGender() == 'F' || getGender() == 'f')
        return "Female";
        else
        return "Invalid gender";
    }
    
    //display method
    public String toString()
    {
        return ("Name : " + getName() + "\n" +
                "Age : " + getAge() + "\n" + 
                "Gender : " + customerGender() + "\n" +
                "Customer Status : " + statusCustomer() + "\n" + 
                "Movie Genre : " + getGenre() + "\n" +
                "Amount of Ticket : " + getTicket() + "\n" );
    }
}