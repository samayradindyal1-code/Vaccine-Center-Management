/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DBconnectivity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

class tbCitizen
{
    DBConnect connect;
    PreparedStatement pst;
    ResultSet rst;

    public tbCitizen()
    {
        connect = new DBConnect();
    }

    // Method to Save Citizen
    void saveCitizen(String name, String fname, String address,
                     String phone, String email,
                     String aadhar, String dor)
    {
        connect.Connect();

        try
        {
            pst = connect.con.prepareCall("{call prcInsertCitizen(?,?,?,?,?,?,?)}");

            pst.setString(1, name);
            pst.setString(2, fname);
            pst.setString(3, address);
            pst.setString(4, phone);
            pst.setString(5, email);
            pst.setString(6, aadhar);
            pst.setString(7, dor);

            if(pst.execute()==false)
                if(pst.getUpdateCount()>0)
                {
                    System.out.println("Citizen Record Saved");
                }
        }
        catch(Exception ex)
        {
            System.out.println("Error in Save Procedure : " + ex);
        }

        connect.DisConnect();
    }

    // Method to Update Citizen
    void updateCitizen(String citizenID, String name,
                       String fname, String address,
                       String phone, String email,
                       String aadhar, String dor)
    {
        connect.Connect();

        try
        {
            pst = connect.con.prepareCall("{call prcUpdateCitizen(?,?,?,?,?,?,?,?)}");

            pst.setInt(1, Integer.parseInt(citizenID));
            pst.setString(2, name);
            pst.setString(3, fname);
            pst.setString(4, address);
            pst.setString(5, phone);
            pst.setString(6, email);
            pst.setString(7, aadhar);
            pst.setString(8, dor);

            if(pst.execute()==false)
                if(pst.getUpdateCount()>0)
                {
                    System.out.println("Citizen Record Updated");
                }
        }
        catch(Exception ex)
        {
            System.out.println("Error in Update Procedure : " + ex);
        }

        connect.DisConnect();
    }
    void displayCitizen()
{
    connect.Connect();

    try
    {
        pst = connect.con.prepareStatement("SELECT * FROM tbCitizen");
        rst = pst.executeQuery();

        while(rst.next())
        {
            System.out.println("--------------------------------");
            System.out.println("Citizen ID   : " + rst.getString(1));
            System.out.println("Name         : " + rst.getString(2));
            System.out.println("Father Name  : " + rst.getString(3));
            System.out.println("Address      : " + rst.getString(4));
            System.out.println("Phone        : " + rst.getString(5));
            System.out.println("Email        : " + rst.getString(6));
            System.out.println("Aadhar       : " + rst.getString(7));
            System.out.println("DOR          : " + rst.getString(8));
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

public class dbCitizen
{
    public static void main(String[] args)
    {
        tbCitizen obj = new tbCitizen();

        // Insert
        obj.saveCitizen("Rahul", "Suresh","Delhi","9876111210", "rahul@gmail.com",
                "111456789012","2025-01-15");
        obj.displayCitizen();
        // Update
        /*
        obj.updateCitizen( "1","Rahul Kumar","Suresh Kumar","Karnal","9999999999","rahulkumar@gmail.com",
                "123456789012","2025-02-10");
        */
    }
}
