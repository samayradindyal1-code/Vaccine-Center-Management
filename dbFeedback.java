/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DBconnectivity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

class tbFeedback
{
    DBConnect connect;
    PreparedStatement pst;
    ResultSet rst;

    public tbFeedback()
    {
        connect = new DBConnect();
    }

    // Method to Save Feedback
    void saveFeedback(String citizenID, String dof,
                      String remarks, String actionDetails,
                      String status)
    {
        connect.Connect();

        try
        {
            pst = connect.con.prepareCall("{call prcInsertFeedback(?,?,?,?,?)}");

            pst.setInt(1, Integer.parseInt(citizenID));
            pst.setString(2, dof);
            pst.setString(3, remarks);
            pst.setString(4, actionDetails);
            pst.setString(5, status);

            if(pst.execute()==false)
                if(pst.getUpdateCount()>0)
                {
                    System.out.println("Feedback Record Saved");
                }
        }
        catch(Exception ex)
        {
            System.out.println("Error in Save Procedure : " + ex);
        }

        connect.DisConnect();
    }

    // Method to Update Feedback
    void updateFeedback(String feedbackID, String citizenID,
                        String dof, String remarks,
                        String actionDetails, String status)
    {
        connect.Connect();

        try
        {
            pst = connect.con.prepareCall("{call prcUpdateFeedback(?,?,?,?,?,?)}");

            pst.setInt(1, Integer.parseInt(feedbackID));
            pst.setInt(2, Integer.parseInt(citizenID));
            pst.setString(3, dof);
            pst.setString(4, remarks);
            pst.setString(5, actionDetails);
            pst.setString(6, status);

            if(pst.execute()==false)
                if(pst.getUpdateCount()>0)
                {
                    System.out.println("Feedback Record Updated");
                }
        }
        catch(Exception ex)
        {
            System.out.println("Error in Update Procedure : " + ex);
        }

        connect.DisConnect();
    }
    void displayFeedback()
{
    connect.Connect();

    try
    {
        pst = connect.con.prepareStatement("SELECT * FROM tbFeedback");
        rst = pst.executeQuery();

        while(rst.next())
        {
            System.out.println("--------------------------------");
            System.out.println("Feedback ID    : " + rst.getString(1));
            System.out.println("Citizen ID     : " + rst.getString(2));
            System.out.println("Date           : " + rst.getString(3));
            System.out.println("Remarks        : " + rst.getString(4));
            System.out.println("Action Details : " + rst.getString(5));
            System.out.println("Status         : " + rst.getString(6));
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

public class dbFeedback
{
    public static void main(String[] args)
    {
        tbFeedback obj = new tbFeedback();

        // Insert
        obj.saveFeedback("1","2025-02-20","Excellent Service", "No Action Required", "Closed");
        obj.displayFeedback();
        // Update
        /*
        obj.updateFeedback(
                "1",
                "1",
                "2025-02-22",
                "Very Good Service",
                "Issue Resolved",
                "Resolved"
        );
        */
    }
}
