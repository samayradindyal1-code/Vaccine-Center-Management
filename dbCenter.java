/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DBconnectivity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

class tbCenter
{
    DBConnect connect;
    PreparedStatement pst;
    ResultSet rst;

    public tbCenter()
    {
        connect = new DBConnect();
    }

    // Method to Save Center
    void saveCenter(String name, String address, String phone,
                    String email, String inchargeName, String timings)
    {
        connect.Connect();

        try
        {
            pst = connect.con.prepareCall("{call prcInsertCenter(?,?,?,?,?,?)}");

            pst.setString(1, name);
            pst.setString(2, address);
            pst.setString(3, phone);
            pst.setString(4, email);
            pst.setString(5, inchargeName);
            pst.setString(6, timings);

            if(pst.execute()==false)
                if(pst.getUpdateCount()>0)
                {
                    System.out.println("Center Record Saved");
                }
        }
        catch(Exception ex)
        {
            System.out.println("Error in Save Procedure : " + ex);
        }

        connect.DisConnect();
    }

    // Method to Update Center
    void updateCenter(String centerID, String name, String address,
                      String phone, String email,
                      String inchargeName, String timings)
    {
        connect.Connect();

        try
        {
            pst = connect.con.prepareCall("{call prcUpdateCenter(?,?,?,?,?,?,?)}");

            pst.setInt(1, Integer.parseInt(centerID));
            pst.setString(2, name);
            pst.setString(3, address);
            pst.setString(4, phone);
            pst.setString(5, email);
            pst.setString(6, inchargeName);
            pst.setString(7, timings);

            if(pst.execute()==false)
                if(pst.getUpdateCount()>0)
                {
                    System.out.println("Center Record Updated");
                }
        }
        catch(Exception ex)
        {
            System.out.println("Error in Update Procedure : " + ex);
        }

        connect.DisConnect();
    }
    void displayCenter()
{
    connect.Connect();

    try
    {
        pst = connect.con.prepareStatement("SELECT * FROM tbCenter");
        rst = pst.executeQuery();

        while(rst.next())
        {
            System.out.println("Center ID : " + rst.getString(1));
            System.out.println("Center Name : " + rst.getString(2));
            System.out.println("Address : " + rst.getString(3));
            System.out.println("Phone : " + rst.getString(4));
            System.out.println("Email : " + rst.getString(5));
            System.out.println("Incharge : " + rst.getString(6));
            System.out.println("Timings : " + rst.getString(7));
            System.out.println("--------------------------------");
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
 
public class dbCenter
{
    public static void main(String[] args)
    {
        tbCenter obj = new tbCenter();

        // Insert
        obj.saveCenter("Civil Hospital","Karnal","9876543210","civil@gmail.com",
                "Dr. Sharma","9 AM - 5 PM");
        obj.displayCenter();
        // Update
        /*
        obj.updateCenter("1","Civil Hospital","Panipat","9999999999","civilhospital@gmail.com",
                "Dr. Amit","8 AM - 6 PM");
        */
    }
}
