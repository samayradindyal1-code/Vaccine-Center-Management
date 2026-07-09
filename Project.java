/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DBconnectivity;
import java.io.IOException;
import java.util.Scanner;
import java.sql.PreparedStatement;
import java.sql.ResultSet;  


public class Project 
{
    public static void main(String[] args) 
    {
        DBConnect cobj = new DBConnect();
        PreparedStatement pst;
        ResultSet rst;
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome To Project");
        pause();
//        clearScreen();
        while(true)
{
    System.out.println("Connect To Project");
    System.out.println("Enter Username");
    String username = sc.nextLine();

    System.out.println("Enter Password");
    String password = sc.nextLine();

    cobj.Connect();

    try
    {
        pst = cobj.con.prepareStatement(
                "SELECT * FROM tbLogin WHERE username=? AND password=?");

        pst.setString(1, username);
        pst.setString(2, password);

        rst = pst.executeQuery();

        if(rst.next())
        {
            System.out.println("Login Successful");
            pause();
            rst.close();
            cobj.DisConnect();
            break;
        }

        rst.close();
        cobj.DisConnect();

        System.out.println("Invalid Username or Password\n");
    }
    catch(Exception ex)
    {
        System.out.println("Error in login : " + ex);
    }
}
        boolean mainExit = false;

while(!mainExit)
{
    System.out.println("\n========== MAIN MENU ==========");
    System.out.println("1. Manage Centers");
    System.out.println("2. Manage Medicines");
    System.out.println("3. Manage Citizens");
    System.out.println("4. Manage Dosages");
    System.out.println("5. Manage Certificates");
    System.out.println("6. Manage Feedback");
    System.out.println("0. Exit");

    System.out.print("Enter Choice : ");
    int mmch = sc.nextInt();

    switch(mmch)
    {
        case 1:

    System.out.println("\n===== Center Menu =====");
    System.out.println("1. Add Center");
    System.out.println("2. View Centers");
    System.out.println("3. Update Center");
    System.out.println("4. Previous Menu");
    System.out.println("0. Exit");

    int cmch = sc.nextInt();
    sc.nextLine();

    switch(cmch)
    {
        case 1:
        {
            tbCenter obj = new tbCenter();

            System.out.print("Center Name : ");
            String name = sc.nextLine();

            System.out.print("Address : ");
            String address = sc.nextLine();

            System.out.print("Phone : ");
            String phone = sc.nextLine();

            System.out.print("Email : ");
            String email = sc.nextLine();

            System.out.print("Incharge Name : ");
            String incharge = sc.nextLine();

            System.out.print("Timings : ");
            String timings = sc.nextLine();

            obj.saveCenter(name,address,phone,email,incharge,timings);
            break;
        }

        case 2:
        {
            tbCenter obj = new tbCenter();
            obj.displayCenter();
            break;
        }

        case 3:
        {
            tbCenter obj = new tbCenter();

            System.out.print("Center ID : ");
            String id = sc.nextLine();

            System.out.print("Center Name : ");
            String name = sc.nextLine();

            System.out.print("Address : ");
            String address = sc.nextLine();

            System.out.print("Phone : ");
            String phone = sc.nextLine();

            System.out.print("Email : ");
            String email = sc.nextLine();

            System.out.print("Incharge Name : ");
            String incharge = sc.nextLine();

            System.out.print("Timings : ");
            String timings = sc.nextLine();

            obj.updateCenter(id,name,address,phone,email,incharge,timings);
            break;
        }

        case 4:
            break;

        case 0:
            System.exit(0);

        default:
            System.out.println("Invalid Choice");
    }
    break;
    case 2:

    System.out.println("\n===== Medicine Menu =====");
    System.out.println("1. Add Medicine");
    System.out.println("2. View Medicines");
    System.out.println("3. Update Medicine");
    System.out.println("4. Previous Menu");
    System.out.println("0. Exit");

    int mdch = sc.nextInt();
    sc.nextLine();

    switch(mdch)
    {
        case 1:
        {
            tbMedicine obj = new tbMedicine();

            System.out.print("Company Name : ");
            String company = sc.nextLine();

            System.out.print("Medicine Name : ");
            String medicine = sc.nextLine();

            System.out.print("DOI : ");
            String doi = sc.nextLine();

            System.out.print("DOE : ");
            String doe = sc.nextLine();

            System.out.print("Quantity : ");
            String qty = sc.nextLine();

            obj.saveMedicine(company,medicine,doi,doe,qty);
            break;
        }

        case 2:
        {
            tbMedicine obj = new tbMedicine();
            obj.displayMedicine();
            break;
        }

        case 3:
        {
            tbMedicine obj = new tbMedicine();

            System.out.print("Medicine ID : ");
            String id = sc.nextLine();

            System.out.print("Company Name : ");
            String company = sc.nextLine();

            System.out.print("Medicine Name : ");
            String medicine = sc.nextLine();

            System.out.print("DOI : ");
            String doi = sc.nextLine();

            System.out.print("DOE : ");
            String doe = sc.nextLine();

            System.out.print("Quantity : ");
            String qty = sc.nextLine();

            obj.updateMedicine(id,company,medicine,doi,doe,qty);
            break;
        }

        case 4:
            break;

        case 0:
            System.exit(0);

        default:
            System.out.println("Invalid Choice");
    }
    break;
    case 3:

    System.out.println("\n===== Citizen Menu =====");
    System.out.println("1. Add Citizen");
    System.out.println("2. View Citizens");
    System.out.println("3. Update Citizen");
    System.out.println("4. Previous Menu");
    System.out.println("0. Exit");

    int cich = sc.nextInt();
    sc.nextLine();

    switch(cich)
    {
        case 1:
        {
            tbCitizen obj = new tbCitizen();

            System.out.print("Name : ");
            String name = sc.nextLine();

            System.out.print("Father Name : ");
            String fname = sc.nextLine();

            System.out.print("Address : ");
            String address = sc.nextLine();

            System.out.print("Phone : ");
            String phone = sc.nextLine();

            System.out.print("Email : ");
            String email = sc.nextLine();

            System.out.print("Aadhar : ");
            String aadhar = sc.nextLine();

            System.out.print("Date of Registration (YYYY-MM-DD) : ");
            String dor = sc.nextLine();

            obj.saveCitizen(name,fname,address,phone,email,aadhar,dor);
            break;
        }

        case 2:
        {
            tbCitizen obj = new tbCitizen();
            obj.displayCitizen();
            break;
        }

        case 3:
        {
            tbCitizen obj = new tbCitizen();

            System.out.print("Citizen ID : ");
            String id = sc.nextLine();

            System.out.print("Name : ");
            String name = sc.nextLine();

            System.out.print("Father Name : ");
            String fname = sc.nextLine();

            System.out.print("Address : ");
            String address = sc.nextLine();

            System.out.print("Phone : ");
            String phone = sc.nextLine();

            System.out.print("Email : ");
            String email = sc.nextLine();

            System.out.print("Aadhar : ");
            String aadhar = sc.nextLine();

            System.out.print("Date of Registration (YYYY-MM-DD) : ");
            String dor = sc.nextLine();

            obj.updateCitizen(id,name,fname,address,phone,email,aadhar,dor);
            break;
        }

        case 4:
            break;

        case 0:
            System.exit(0);

        default:
            System.out.println("Invalid Choice");
    }
    break;
    case 4:

    System.out.println("\n===== Dosage Menu =====");
    System.out.println("1. Add Dosage");
    System.out.println("2. View Dosages");
    System.out.println("3. Update Dosage");
    System.out.println("4. Previous Menu");
    System.out.println("0. Exit");

    int dmch = sc.nextInt();
    sc.nextLine();

    switch(dmch)
    {
        case 1:
        {
            tbDosage obj = new tbDosage();

            System.out.print("Center ID : ");
            String centerID = sc.nextLine();

            System.out.print("Citizen ID : ");
            String citizenID = sc.nextLine();

            System.out.print("Medicine ID : ");
            String medicineID = sc.nextLine();

            System.out.print("Dose 1 Date (YYYY-MM-DD) : ");
            String dovOne = sc.nextLine();

            System.out.print("Dose 1 Time (HH:MM:SS) : ");
            String timeOne = sc.nextLine();

            System.out.print("Next Date (YYYY-MM-DD) : ");
            String nextDate = sc.nextLine();

            System.out.print("Dose 2 Date (YYYY-MM-DD) : ");
            String dovTwo = sc.nextLine();

            System.out.print("Dose 2 Time (HH:MM:SS) : ");
            String timeTwo = sc.nextLine();

            obj.saveDosage(centerID, citizenID, medicineID,
                           dovOne, timeOne, nextDate, dovTwo, timeTwo);
            break;
        }

        case 2:
        {
            tbDosage obj = new tbDosage();
            obj.displayDosage();
            break;
        }

        case 3:
        {
            tbDosage obj = new tbDosage();

            System.out.print("Dosage ID : ");
            String dosageID = sc.nextLine();

            System.out.print("Center ID : ");
            String centerID = sc.nextLine();

            System.out.print("Citizen ID : ");
            String citizenID = sc.nextLine();

            System.out.print("Medicine ID : ");
            String medicineID = sc.nextLine();

            System.out.print("Dose 1 Date (YYYY-MM-DD) : ");
            String dovOne = sc.nextLine();

            System.out.print("Dose 1 Time (HH:MM:SS) : ");
            String timeOne = sc.nextLine();

            System.out.print("Next Date (YYYY-MM-DD) : ");
            String nextDate = sc.nextLine();

            System.out.print("Dose 2 Date (YYYY-MM-DD) : ");
            String dovTwo = sc.nextLine();

            System.out.print("Dose 2 Time (HH:MM:SS) : ");
            String timeTwo = sc.nextLine();

            obj.updateDosage(dosageID, centerID, citizenID, medicineID,
                             dovOne, timeOne, nextDate, dovTwo, timeTwo);
            break;
        }

        case 4:
            break;

        case 0:
            System.exit(0);

        default:
            System.out.println("Invalid Choice");
    }
    break;
    case 5:

    System.out.println("\n===== Certificate Menu =====");
    System.out.println("1. Add Certificate");
    System.out.println("2. View Certificates");
    System.out.println("3. Update Certificate");
    System.out.println("4. Previous Menu");
    System.out.println("0. Exit");

    int certch = sc.nextInt();
    sc.nextLine();

    switch(certch)
    {
        case 1:
        {
            tbCertificate obj = new tbCertificate();

            System.out.print("Dosage ID : ");
            String dosageID = sc.nextLine();

            System.out.print("Issue Date (YYYY-MM-DD) : ");
            String issueDate = sc.nextLine();

            System.out.print("Certificate No : ");
            String certNo = sc.nextLine();

            System.out.print("Status : ");
            String status = sc.nextLine();

            obj.saveCertificate(dosageID, issueDate, certNo, status);
            break;
        }

        case 2:
        {
            tbCertificate obj = new tbCertificate();
            obj.displayCertificate();
            break;
        }

        case 3:
        {
            tbCertificate obj = new tbCertificate();

            System.out.print("Certificate ID : ");
            String certID = sc.nextLine();

            System.out.print("Dosage ID : ");
            String dosageID = sc.nextLine();

            System.out.print("Issue Date (YYYY-MM-DD) : ");
            String issueDate = sc.nextLine();

            System.out.print("Certificate No : ");
            String certNo = sc.nextLine();

            System.out.print("Status : ");
            String status = sc.nextLine();

            obj.updateCertificate(certID, dosageID, issueDate, certNo, status);
            break;
        }

        case 4:
            break;

        case 0:
            System.exit(0);

        default:
            System.out.println("Invalid Choice");
    }
    break;
    case 6:

    System.out.println("\n===== Feedback Menu =====");
    System.out.println("1. Add Feedback");
    System.out.println("2. View Feedback");
    System.out.println("3. Update Feedback");
    System.out.println("4. Previous Menu");
    System.out.println("0. Exit");

    int fbch = sc.nextInt();
    sc.nextLine();

    switch(fbch)
    {
        case 1:
        {
            tbFeedback obj = new tbFeedback();

            System.out.print("Citizen ID : ");
            String citizenID = sc.nextLine();

            System.out.print("Date of Feedback (YYYY-MM-DD) : ");
            String dof = sc.nextLine();

            System.out.print("Remarks : ");
            String remarks = sc.nextLine();

            System.out.print("Action Details : ");
            String action = sc.nextLine();

            System.out.print("Status : ");
            String status = sc.nextLine();

            obj.saveFeedback(citizenID, dof, remarks, action, status);
            break;
        }

        case 2:
        {
            tbFeedback obj = new tbFeedback();
            obj.displayFeedback();
            break;
        }

        case 3:
        {
            tbFeedback obj = new tbFeedback();

            System.out.print("Feedback ID : ");
            String feedbackID = sc.nextLine();

            System.out.print("Citizen ID : ");
            String citizenID = sc.nextLine();

            System.out.print("Date of Feedback (YYYY-MM-DD) : ");
            String dof = sc.nextLine();

            System.out.print("Remarks : ");
            String remarks = sc.nextLine();

            System.out.print("Action Details : ");
            String action = sc.nextLine();

            System.out.print("Status : ");
            String status = sc.nextLine();

            obj.updateFeedback(feedbackID, citizenID, dof, remarks, action, status);
            break;
        }

        case 4:
            break;

        case 0:
            System.out.println("Thank You...");
            System.exit(0);
            break;

        default:
            System.out.println("Invalid Choice");
    }
    break;
        case 0:
            mainExit = true;
            System.out.println("Thank You");
            break;

        default:
            System.out.println("Invalid Choice");
    }
}
}
    static void pause() 
    {
        System.out.println("\nPress Enter To Continue...");
        try 
        {
            System.in.read();            
        } 
        catch(Exception e) 
        {}
    }

    static void clearScreen() 
    {
        for(int i = 0; i < 2; i++)
            System.out.println();
    }
}