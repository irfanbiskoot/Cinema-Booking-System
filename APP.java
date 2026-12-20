//class application
import java.io.*;
import java.util.StringTokenizer;

public class APP
{
    public static void main(String[]args)
    {   
        try{
            FileReader fr = new FileReader("user.txt");
            BufferedReader br = new BufferedReader(fr);
            FileWriter fw = new FileWriter("output.txt");
            BufferedWriter bw = new BufferedWriter(fw);
            PrintWriter pw = new PrintWriter(bw);
            
            String line = br.readLine();
            int i = 0;
            Cinema[] cinArr = new Cinema[10];
            
            // Counters for summary
            int studentCount = 0;
            int regularCount = 0;
            double studentTotalPrice = 0.0;
            double regularTotalPrice = 0.0;
            
            // Genre counters
            int actionCount = 0;
            int horrorCount = 0;
            int romanceCount = 0;
            
            while(line != null)
            {
                StringTokenizer st = new StringTokenizer(line, ";");
                
                String cusName = st.nextToken();
                int cusAge = Integer.parseInt(st.nextToken());
                char cusGender = st.nextToken().charAt(0);
                int cusTicket = Integer.parseInt(st.nextToken());
                char cusType = st.nextToken().charAt(0);
                
                // Convert Y/N to boolean
                char membershipChar = st.nextToken().charAt(0);
                boolean cusMembership = false;
                if(membershipChar == 'Y' || membershipChar == 'y')
                {
                    cusMembership = true;
                }
                
                char cusGenre = st.nextToken().charAt(0);
                int cusLocation = Integer.parseInt(st.nextToken());
                double cusTime = Double.parseDouble(st.nextToken());
                
                // Create appropriate customer object based on type
                Customer cus;
                if(cusType == 'S' || cusType == 's')
                {
                    cus = new StudentCustomer(cusName, cusAge, cusGender, cusTicket, cusType, cusMembership, cusGenre);
                    studentCount++;
                    studentTotalPrice = studentTotalPrice + ((StudentCustomer)cus).calculateTicket();
                }
                else
                {
                    cus = new RegularCustomer(cusName, cusAge, cusGender, cusTicket, cusType, cusMembership, cusGenre);
                    regularCount++;
                    regularTotalPrice = regularTotalPrice + ((RegularCustomer)cus).calculateTicket();
                }
                
                // Count genres
                if(cusGenre == 'A' || cusGenre == 'a')
                {
                    actionCount++;
                }
                else if(cusGenre == 'H' || cusGenre == 'h')
                {
                    horrorCount++;
                }
                else if(cusGenre == 'R' || cusGenre == 'r')
                {
                    romanceCount++;
                }
                
                Cinema ci = new Cinema(cusLocation, cusTime, cus);
                cinArr[i] = ci;
                i++;
                
                line = br.readLine();
            }
            
            // Display all tickets
            System.out.println("========================================");
            System.out.println("       CINEMA TICKET BOOKING SYSTEM     ");
            System.out.println("========================================\n");
            
            for(int y = 0; y < i; y++)
            {
                System.out.println("--- Ticket #" + (y + 1) + " ---");
                System.out.println(cinArr[y].toString());
                System.out.println();
                
                // Also write to output file
                pw.println("--- Ticket #" + (y + 1) + " ---");
                pw.println(cinArr[y].toString());
                pw.println();
            }
            
            // ===== SUMMARY SECTION =====
            System.out.println("\n");
            System.out.println("******************************************");
            System.out.println("*           BOOKING SUMMARY              *");
            System.out.println("******************************************");
            System.out.println("  Total Bookings: " + i);
            System.out.println("******************************************");
            
            // Customer Type Summary
            System.out.println("\n--- CUSTOMER TYPE BREAKDOWN ---");
            System.out.println("Student Customers: " + studentCount);
            if(studentCount > 0)
            {
                System.out.println("  Total Revenue: RM" + String.format("%.2f", studentTotalPrice));
                System.out.println("  Average per Student: RM" + String.format("%.2f", studentTotalPrice / studentCount));
            }
            
            System.out.println("\nRegular Customers: " + regularCount);
            if(regularCount > 0)
            {
                System.out.println("  Total Revenue: RM" + String.format("%.2f", regularTotalPrice));
                System.out.println("  Average per Customer: RM" + String.format("%.2f", regularTotalPrice / regularCount));
            }
            
            // Total Revenue
            double totalRevenue = studentTotalPrice + regularTotalPrice;
            System.out.println("\n--- TOTAL REVENUE ---");
            System.out.println("Total Revenue from All Bookings: RM" + String.format("%.2f", totalRevenue));
            
            // Genre Preferences
            System.out.println("\n--- GENRE PREFERENCES ---");
            System.out.println("Action Movies: " + actionCount + " booking(s)");
            System.out.println("Horror Movies: " + horrorCount + " booking(s)");
            System.out.println("Romance Movies: " + romanceCount + " booking(s)");
            
            // Most popular genre
            String mostPopular = "";
            int maxCount = 0;
            
            if(actionCount > maxCount)
            {
                maxCount = actionCount;
                mostPopular = "Action";
            }
            if(horrorCount > maxCount)
            {
                maxCount = horrorCount;
                mostPopular = "Horror";
            }
            if(romanceCount > maxCount)
            {
                maxCount = romanceCount;
                mostPopular = "Romance";
            }
            
            if(maxCount > 0)
            {
                System.out.println("\nMost Popular Genre: " + mostPopular + " (" + maxCount + " booking(s))");
            }
            
            System.out.println("**********************************");
            
            // Write summary to output file as well
            pw.println("\n");
            pw.println("******************************************");
            pw.println("*           BOOKING SUMMARY              *");
            pw.println("******************************************");
            pw.println("  Total Bookings: " + i);
            pw.println("******************************************");
            
            pw.println("\n--- CUSTOMER TYPE BREAKDOWN ---");
            pw.println("Student Customers: " + studentCount);
            if(studentCount > 0)
            {
                pw.println("  Total Revenue: RM" + String.format("%.2f", studentTotalPrice));
                pw.println("  Average per Student: RM" + String.format("%.2f", studentTotalPrice / studentCount));
            }
            
            pw.println("\nRegular Customers: " + regularCount);
            if(regularCount > 0)
            {
                pw.println("  Total Revenue: RM" + String.format("%.2f", regularTotalPrice));
                pw.println("  Average per Customer: RM" + String.format("%.2f", regularTotalPrice / regularCount));
            }
            
            pw.println("\n--- TOTAL REVENUE ---");
            pw.println("Total Revenue from All Bookings: RM" + String.format("%.2f", totalRevenue));
            
            pw.println("\n--- GENRE PREFERENCES ---");
            pw.println("Action Movies: " + actionCount + " booking(s)");
            pw.println("Horror Movies: " + horrorCount + " booking(s)");
            pw.println("Romance Movies: " + romanceCount + " booking(s)");
            
            if(maxCount > 0)
            {
                pw.println("\nMost Popular Genre: " + mostPopular + " (" + maxCount + " booking(s))");
            }
            
            pw.println("******************************************");
            br.close();
            pw.close();
        }
        catch(FileNotFoundException fnf)
        {
            System.out.println("Input file does not exist");
        }
        catch(EOFException eof)
        {
            System.out.println(eof.getMessage());
        }
        catch(IOException io)
        {
            System.out.println(io.getMessage());
        }
    }
}