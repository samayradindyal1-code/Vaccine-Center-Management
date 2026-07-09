
package DBconnectivity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

class tbLogin
{
    DBConnect connect;
    PreparedStatement pst;
    ResultSet rst;

    public tbLogin()
    {
        connect = new DBConnect();
    }

    // Method to Save Login
    void saveLogin(String username, String password)
    {
        connect.Connect();

        try
        {
            pst = connect.con.prepareCall("{call prcInsertLogin(?,?)}");

            pst.setString(1, username);
            pst.setString(2, password);

            if(pst.execute()==false)
                if(pst.getUpdateCount()>0)
                {
                    System.out.println("Login Record Saved");
                }
        }
        catch(Exception ex)
        {
            System.out.println("Error in Save Procedure : " + ex);
        }

        connect.DisConnect();
    }

    // Method to Update Login
    void updateLogin(String username, String password)
    {
        connect.Connect();

        try
        {
            pst = connect.con.prepareCall("{call prcUpdateLogin(?,?)}");

            pst.setString(1, username);
            pst.setString(2, password);

            if(pst.execute()==false)
                if(pst.getUpdateCount()>0)
                {
                    System.out.println("Login Record Updated");
                }
        }
        catch(Exception ex)
        {
            System.out.println("Error in Update Procedure : " + ex);
        }

        connect.DisConnect();
    }
}

public class dbLogin
{
    public static void main(String[] args)
    {
        tbLogin obj = new tbLogin();

        // Insert
        obj.saveLogin("admin11","admin123");

        // Update
        //obj.updateLogin("admin11","newpassword123");
    }
}