/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DBconnectivity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

class tbMedicine
{
    DBConnect connect;
    PreparedStatement pst;
    ResultSet rst;

    public tbMedicine()
    {
        connect = new DBConnect();
    }

    // Method to Save Medicine
    void saveMedicine(String companyName, String medicineName,
                      String doi, String doe, String quantity)
    {
        connect.Connect();

        try
        {
            pst = connect.con.prepareCall("{call prcInsertMedicine(?,?,?,?,?)}");

            pst.setString(1, companyName);
            pst.setString(2, medicineName);
            pst.setString(3, doi);
            pst.setString(4, doe);
            pst.setInt(5, Integer.parseInt(quantity));

            if(pst.execute()==false)
                if(pst.getUpdateCount()>0)
                {
                    System.out.println("Medicine Record Saved");
                }
        }
        catch(Exception ex)
        {
            System.out.println("Error in Save Procedure : " + ex);
        }

        connect.DisConnect();
    }

    // Method to Update Medicine
    void updateMedicine(String medicineID, String companyName,
                        String medicineName, String doi,
                        String doe, String quantity)
    {
        connect.Connect();

        try
        {
            pst = connect.con.prepareCall("{call prcUpdateMedicine(?,?,?,?,?,?)}");

            pst.setInt(1, Integer.parseInt(medicineID));
            pst.setString(2, companyName);
            pst.setString(3, medicineName);
            pst.setString(4, doi);
            pst.setString(5, doe);
            pst.setInt(6, Integer.parseInt(quantity));

            if(pst.execute()==false)
                if(pst.getUpdateCount()>0)
                {
                    System.out.println("Medicine Record Updated");
                }
        }
        catch(Exception ex)
        {
            System.out.println("Error in Update Procedure : " + ex);
        }

        connect.DisConnect();
    }
    void displayMedicine()
{
    connect.Connect();

    try
    {
        pst = connect.con.prepareStatement("SELECT * FROM tbMedicine");
        rst = pst.executeQuery();

        while(rst.next())
        {
            System.out.println("--------------------------------");
            System.out.println("Medicine ID   : " + rst.getString(1));
            System.out.println("Company Name  : " + rst.getString(2));
            System.out.println("Medicine Name : " + rst.getString(3));
            System.out.println("DOI           : " + rst.getString(4));
            System.out.println("DOE           : " + rst.getString(5));
            System.out.println("Quantity      : " + rst.getString(6));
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

public class dbMedicine
{
    public static void main(String[] args)
    {
        tbMedicine obj = new tbMedicine();

        // Insert
        obj.saveMedicine("Sun Pharma","Paracetamol 650","2024-01-01","2026-01-01","500");
        obj.displayMedicine();
        // Update
        /*
        obj.updateMedicine("1","Cipla","Paracetamol 500","2024-02-01","2026-02-01","800");
        */
    }
}