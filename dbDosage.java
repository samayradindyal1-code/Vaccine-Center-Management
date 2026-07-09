/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DBconnectivity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

class tbDosage
{
    DBConnect connect;
    PreparedStatement pst;
    ResultSet rst;

    public tbDosage()
    {
        connect = new DBConnect();
    }

    // Method to Save Dosage
    void saveDosage(String centerID, String citizenID, String medicineID,
                    String dovOne, String timeOne,
                    String nextDate, String dovTwo, String timeTwo)
    {
        connect.Connect();

        try
        {
            pst = connect.con.prepareCall("{call prcInsertDosage(?,?,?,?,?,?,?,?)}");

            pst.setInt(1, Integer.parseInt(centerID));
            pst.setInt(2, Integer.parseInt(citizenID));
            pst.setInt(3, Integer.parseInt(medicineID));
            pst.setString(4, dovOne);
            pst.setString(5, timeOne);
            pst.setString(6, nextDate);
            pst.setString(7, dovTwo);
            pst.setString(8, timeTwo);

            if(pst.execute()==false)
                if(pst.getUpdateCount()>0)
                {
                    System.out.println("Dosage Record Saved");
                }
        }
        catch(Exception ex)
        {
            System.out.println("Error in Save Procedure : " + ex);
        }

        connect.DisConnect();
    }

    // Method to Update Dosage
    void updateDosage(String dosageID, String centerID,
                      String citizenID, String medicineID,
                      String dovOne, String timeOne,
                      String nextDate, String dovTwo,
                      String timeTwo)
    {
        connect.Connect();

        try
        {
            pst = connect.con.prepareCall("{call prcUpdateDosage(?,?,?,?,?,?,?,?,?)}");

            pst.setInt(1, Integer.parseInt(dosageID));
            pst.setInt(2, Integer.parseInt(centerID));
            pst.setInt(3, Integer.parseInt(citizenID));
            pst.setInt(4, Integer.parseInt(medicineID));
            pst.setString(5, dovOne);
            pst.setString(6, timeOne);
            pst.setString(7, nextDate);
            pst.setString(8, dovTwo);
            pst.setString(9, timeTwo);

            if(pst.execute()==false)
                if(pst.getUpdateCount()>0)
                {
                    System.out.println("Dosage Record Updated");
                }
        }
        catch(Exception ex)
        {
            System.out.println("Error in Update Procedure : " + ex);
        }

        connect.DisConnect();
    }
    void displayDosage()
{
    connect.Connect();

    try
    {
        pst = connect.con.prepareStatement("SELECT * FROM tbDosage");
        rst = pst.executeQuery();

        while(rst.next())
        {
            System.out.println("--------------------------------");
            System.out.println("Dosage ID    : " + rst.getString(1));
            System.out.println("Center ID    : " + rst.getString(2));
            System.out.println("Citizen ID   : " + rst.getString(3));
            System.out.println("Medicine ID  : " + rst.getString(4));
            System.out.println("Dose 1 Date  : " + rst.getString(5));
            System.out.println("Dose 1 Time  : " + rst.getString(6));
            System.out.println("Next Date    : " + rst.getString(7));
            System.out.println("Dose 2 Date  : " + rst.getString(8));
            System.out.println("Dose 2 Time  : " + rst.getString(9));
        }

        rst.close();
    }
    catch(Exception ex)
    {
        System.out.println("Error in Display : " + ex);
    }

    connect.DisConnect();
}
    int getCitizenID(String aadhar)
{
    int citizenID = 0;

    connect.Connect();

    try
    {
        pst = connect.con.prepareStatement(
            "SELECT CitizenID FROM tbCitizen WHERE Aadhar=?"
        );

        pst.setString(1, aadhar);

        rst = pst.executeQuery();

        if(rst.next())
        {
            citizenID = rst.getInt("CitizenID");
        }

        rst.close();
    }
    catch(Exception ex)
    {
        System.out.println("Error : " + ex);
    }

    connect.DisConnect();

    return citizenID;
}
    boolean dosageExists(int citizenID)
{
    boolean found = false;

    connect.Connect();

    try
    {
        pst = connect.con.prepareStatement(
                "SELECT * FROM tbDosage WHERE CitizenID=?");

        pst.setInt(1, citizenID);

        rst = pst.executeQuery();

        if(rst.next())
        {
            found = true;
        }

        rst.close();
    }
    catch(Exception ex)
    {
        System.out.println("Error : " + ex);
    }

    connect.DisConnect();

    return found;
}
    int getDosageID(int citizenID)
{
    int dosageID = 0;

    connect.Connect();

    try
    {
        pst = connect.con.prepareStatement(
                "SELECT DosageID FROM tbDosage WHERE CitizenID=?");

        pst.setInt(1, citizenID);

        rst = pst.executeQuery();

        if(rst.next())
        {
            dosageID = rst.getInt("DosageID");
        }

        rst.close();
    }
    catch(Exception ex)
    {
        System.out.println("Error : " + ex);
    }

    connect.DisConnect();

    return dosageID;
}
    String[] getDosageDetails(int citizenID)
{
    String data[] = new String[5];

    connect.Connect();

    try
    {
        pst = connect.con.prepareStatement(
        "SELECT CenterID, MedicineID, DOVOne, TimeOne, NextDate FROM tbDosage WHERE CitizenID=?");

        pst.setInt(1, citizenID);

        rst = pst.executeQuery();

        if(rst.next())
        {
            data[0] = rst.getString("CenterID");
            data[1] = rst.getString("MedicineID");
            data[2] = rst.getString("DOVOne");
            data[3] = rst.getString("TimeOne");
            data[4] = rst.getString("NextDate");
        }

        rst.close();
    }
    catch(Exception ex)
    {
        System.out.println("Error : " + ex);
    }

    connect.DisConnect();

    return data;
}
    void manageDosage(String aadhar)
{
    Scanner sc = new Scanner(System.in);

    // Fetch Citizen ID
    int citizenID = getCitizenID(aadhar);

    if(citizenID == 0)
    {
        System.out.println("Citizen Not Found.");
        return;
    }

    // Check if dosage record exists
    if(!dosageExists(citizenID))
    {
        System.out.println("\n===== FIRST DOSE =====");

        System.out.print("Center ID : ");
        String centerID = sc.nextLine();

        System.out.print("Medicine ID : ");
        String medicineID = sc.nextLine();

        System.out.print("Dose 1 Date (YYYY-MM-DD) : ");
        String dovOne = sc.nextLine();

        System.out.print("Dose 1 Time : ");
        String timeOne = sc.nextLine();

        System.out.print("Next Dose Date (YYYY-MM-DD) : ");
        String nextDate = sc.nextLine();

        saveDosage(
    centerID,
    String.valueOf(citizenID),
    medicineID,
    dovOne,
    timeOne,
    nextDate,
    null,
    null

        );

        System.out.println("First Dose Saved Successfully.");
    }
    else
    {
        System.out.println("\n===== SECOND DOSE =====");

        int dosageID = getDosageID(citizenID);

        String data[] = getDosageDetails(citizenID);

        String centerID = data[0];
        String medicineID = data[1];
        String dovOne = data[2];
        String timeOne = data[3];
        String nextDate = data[4];

        System.out.print("Dose 2 Date (YYYY-MM-DD) : ");
        String dovTwo = sc.nextLine();

        System.out.print("Dose 2 Time : ");
        String timeTwo = sc.nextLine();

        updateDosage(
                String.valueOf(dosageID),
                centerID,
                String.valueOf(citizenID),
                medicineID,
                dovOne,
                timeOne,
                nextDate,
                dovTwo,
                timeTwo
        );

        System.out.println("Second Dose Updated Successfully.");
    }
}
}

public class dbDosage
{
    public static void main(String[] args)
    {
        tbDosage obj = new tbDosage();

        // Insert
        //obj.saveDosage("1","1","1","2025-01-10","10:00:00","2025-02-10","2025-02-10","10:00:00");
        //obj.displayDosage();
//       int id = obj.getCitizenID("123456789012");
        
//        if(id > 0)
//    {
//        System.out.println("Citizen Found");
//        System.out.println("Citizen ID = " + id);
//    }
//    else
//    {
//        System.out.println("Citizen Not Found");
//    }


//if(id>0)
//{
//    System.out.println("Citizen Found");
//    System.out.println("Citizen ID = " + id);
//
//    if(obj.dosageExists(id))
//    {
//        System.out.println("First Dose Already Given");
//    }
//    else
//    {
//        System.out.println("No Dosage Record Found");
//    }
//}
//else
//{
//    System.out.println("Citizen Not Found");
//}


//int citizenID = obj.getCitizenID("123456789012");
//
//System.out.println("CitizenID = " + citizenID);
//
//if(obj.dosageExists(citizenID))
//{
//    int dosageID = obj.getDosageID(citizenID);
//
//    System.out.println("DosageID = " + dosageID);
//}
//else
//{
//    System.out.println("No Dosage Record");
//}
    obj.manageDosage("123456789012");

        // Update
        /*
        obj.updateDosage("1","2","2","2","2025-01-15","11:00:00","2025-02-15","2025-02-15","11:00:00");
        */
    }
}
