/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DBconnectivity;

import java.sql.*;

public class DBConnect
{
    public Connection con;

    public void Connect()
    {
        try
        {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/VaccinationDB",
                    "root",
                    "password");

            System.out.println("Connected");
        }
        catch(Exception ex)
        {
            System.out.println("Error in Connection : " + ex);
        }
    }

    public void DisConnect()
    {
        try
        {
            if(con!=null)
                con.close();

            System.out.println("Disconnected");
        }
        catch(Exception ex)
        {
            System.out.println("Error in Disconnection : " + ex);
        }
    }
}
