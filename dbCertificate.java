/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DBconnectivity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

class tbCertificate
{
    DBConnect connect;
    PreparedStatement pst;
    ResultSet rst;

    public tbCertificate()
    {
        connect = new DBConnect();
    }
     
    void generateCertificate(String aadhar)
{
    connect.Connect();

    try
    {
        pst = connect.con.prepareStatement(
"SELECT d.DosageID,c.CitizenID,c.Name,c.Fname,c.Address,c.Phone,c.Email,c.Aadhar,c.DOR," +
"ce.Name AS CenterName," +
"m.MedicineName," +
"d.DOVOne,d.TimeOne,d.DOVTwo,d.TimeTwo " +
"FROM tbCitizen c " +
"INNER JOIN tbDosage d ON c.CitizenID=d.CitizenID " +
"INNER JOIN tbCenter ce ON d.CenterID=ce.CenterID " +
"INNER JOIN tbMedicine m ON d.MedicineID=m.MedicineID " +
"WHERE c.Aadhar=?");

        pst.setString(1,aadhar);

        rst = pst.executeQuery();

        if(rst.next())
        {
            System.out.println("\n========== VACCINATION CERTIFICATE ==========");

System.out.println("Citizen ID   : " + rst.getString("CitizenID"));
System.out.println("Name         : " + rst.getString("Name"));
System.out.println("Father Name  : " + rst.getString("Fname"));
System.out.println("Address      : " + rst.getString("Address"));
System.out.println("Phone        : " + rst.getString("Phone"));
System.out.println("Email        : " + rst.getString("Email"));
System.out.println("Aadhar No    : " + rst.getString("Aadhar"));
System.out.println("Registration : " + rst.getString("DOR"));

System.out.println("----------------------------------------");

System.out.println("Center Name  : " + rst.getString("CenterName"));
System.out.println("Medicine     : " + rst.getString("MedicineName"));

System.out.println("----------------------------------------");

System.out.println("Dose 1 Date  : " + rst.getString("DOVOne"));
System.out.println("Dose 1 Time  : " + rst.getString("TimeOne"));
System.out.println("Dose 2 Date  : " + rst.getString("DOVTwo"));
System.out.println("Dose 2 Time  : " + rst.getString("TimeTwo"));

System.out.println("========================================");

int dosageID = rst.getInt("DosageID");
saveCertificate(dosageID);
        }
        else
        {
            System.out.println("Certificate Not Found.");
        }

        rst.close();
    }
    catch(Exception ex)
    {
        System.out.println("Error : " + ex);
    }

    connect.DisConnect();
}
    void saveCertificate(int dosageID)
{
    connect.Connect();

    try
    {
        pst = connect.con.prepareCall("{call prcInsertCertificate(?,?,?,?)}");

        pst.setInt(1, dosageID);

        java.sql.Date today = new java.sql.Date(System.currentTimeMillis());
        pst.setDate(2, today);

        String certNo = "CERT" + System.currentTimeMillis();
        pst.setString(3, certNo);

        // 4th Parameter (Status)
        pst.setString(4, "Issued");

        if(pst.execute()==false)
        {
            if(pst.getUpdateCount()>0)
            {
                System.out.println("\nCertificate Saved Successfully");
                System.out.println("Certificate Number : " + certNo);
            }
        }
    }
    catch(Exception ex)
    {
        System.out.println("Error : " + ex);
    }

    connect.DisConnect();
}
    // Method to Save Certificate
    void saveCertificate(String dosageID, String issueDate,
                         String certiNo, String status)
    {
        connect.Connect();

        try
        {
            pst = connect.con.prepareCall("{call prcInsertCertificate(?,?,?,?)}");

            pst.setInt(1, Integer.parseInt(dosageID));
            pst.setString(2, issueDate);
            pst.setString(3, certiNo);
            pst.setString(4, status);

            if(pst.execute()==false)
                if(pst.getUpdateCount()>0)
                {
                    System.out.println("Certificate Record Saved");
                }
        }
        catch(Exception ex)
        {
            System.out.println("Error in Save Procedure : " + ex);
        }

        connect.DisConnect();
    }

    // Method to Update Certificate
    void updateCertificate(String certificateID, String dosageID,
                           String issueDate, String certiNo,
                           String status)
    {
        connect.Connect();

        try
        {
            pst = connect.con.prepareCall("{call prcUpdateCertificate(?,?,?,?,?)}");

            pst.setInt(1, Integer.parseInt(certificateID));
            pst.setInt(2, Integer.parseInt(dosageID));
            pst.setString(3, issueDate);
            pst.setString(4, certiNo);
            pst.setString(5, status);

            if(pst.execute()==false)
                if(pst.getUpdateCount()>0)
                {
                    System.out.println("Certificate Record Updated");
                }
        }
        catch(Exception ex)
        {
            System.out.println("Error in Update Procedure : " + ex);
        }

        connect.DisConnect();
    }
    void displayCertificate()
{
    connect.Connect();

    try
    {
        pst = connect.con.prepareStatement("SELECT * FROM tbCertificate");
        rst = pst.executeQuery();

        while(rst.next())
        {
            System.out.println("--------------------------------");
            System.out.println("Certificate ID : " + rst.getString(1));
            System.out.println("Dosage ID      : " + rst.getString(2));
            System.out.println("Issue Date     : " + rst.getString(3));
            System.out.println("Certificate No : " + rst.getString(4));
            System.out.println("Status         : " + rst.getString(5));
        }

        rst.close();
    }
    catch(Exception ex)
    {
        System.out.println("Error in Display : " + ex);
    }

    connect.DisConnect();
}
}

public class dbCertificate
{
    public static void main(String[] args)
    {
        tbCertificate obj = new tbCertificate();
       
        // Insert
//        obj.saveCertificate("1","2025-02-15","CERT1331","Issued");
//        obj.displayCertificate();
        obj.generateCertificate("123456789012");
        
        
        // Update
        /*
        obj.updateCertificate("1","1","2025-02-20","CERT1001","Verified");
        */
    }
}
