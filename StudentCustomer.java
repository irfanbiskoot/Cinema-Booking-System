public class StudentCustomer extends Customer
{
    private double discountPercent;
    private double finalPrice;
    private int serviceFee = 3;
    private double taxRate = 0.12;
    
    public StudentCustomer(String n,int a,char g,int tct,char cT,boolean mbr,char gr)
    {
        super(n,a,g,tct,cT,mbr,gr);
    }
    
    public double discoutApplied()
    {   
        // Students ALWAYS get 10% discount
        if(super.getCustomerType() == 'S' || super.getCustomerType() == 's')
        {
            discountPercent = 0.10;
        }
        else
        {
            discountPercent = 0.00;
        }
        return discountPercent;
    }
    
    public double ticketBaseGenre()
    {
        double priceGenre;
        if(super.getGenre() == 'H' || super.getGenre() == 'h')
        {
            priceGenre = 22.00;
        }
        else if(super.getGenre() == 'A' || super.getGenre() == 'a')
        {
            priceGenre = 20.00;
        }
        else if(super.getGenre() == 'R' || super.getGenre() == 'r')
        {
            priceGenre = 18.00;
        }
        else
        {
            priceGenre = 0.00;
        }
        return priceGenre;
    } 
    
    // FIXED CALCULATION
    public double calculateTicket()
    {
        double subtotal,tax,totalBeforeDiscount,discount;
        subtotal = ticketBaseGenre() * super.getTicket();
        tax = subtotal * taxRate;
        totalBeforeDiscount = subtotal + tax + serviceFee;
        discount = totalBeforeDiscount * discoutApplied();
        finalPrice = totalBeforeDiscount - discount;
        return finalPrice;
    }
    
    public String toString()
    {
        return super.toString() + "Ticket Price : RM" + String.format("%.2f", calculateTicket());
    }
}