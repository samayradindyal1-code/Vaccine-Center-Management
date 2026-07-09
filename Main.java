/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DBconnectivity;
import java.sql.*;

class DBConnect1
{
    public Connection con;
    PreparedStatement pst;
    ResultSet rst;

    public void Connect()
    {
        try
        {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/samayradb","root","password");

            System.out.println("Connected");
        }
        catch(Exception ex)
        {
            System.out.println("Error in connection: " + ex);
        }
    }
    public void DisConnect()
    {
        try
        {
            con.close();
            System.out.println("Disconnected");
        }
        catch(Exception ex)
        {
            System.out.println("Error in disconnection");
        }
    }
    public void display()
    {
        try
        {
            pst = con.prepareStatement("Select * from tbStudent");
            rst = pst.executeQuery();
            while(rst.next())
            {
                System.out.println("Student ID = "+ rst.getString(1));
                System.out.println("Student Name = "+ rst.getString(2));
                System.out.println("Student Address = "+ rst.getString(3));
                System.out.println("Student Course = "+ rst.getString(4));
                System.out.println("Student Fee = "+ rst.getString(5));
                System.out.println("Student DOJ = "+ rst.getString(6));
            }
            rst.close();
        }
        catch(Exception ex)
        {
            System.out.println("Error in query "+ex);
        }        
    }
      void saveData(String name, String add, String course, String Fee, String doj)
        {
            try
            {
                pst = con.prepareStatement("INSERT INTO tbStudent(name,address,course,fee,doj) VALUES(?,?,?,?,?)");
                //pst.setLong(1,Long.parseLong(id));
                pst.setString(1,name);
                pst.setString(2,add);
                pst.setString(3,course);
                pst.setDouble(4,Double.parseDouble(Fee));
                pst.setString(5,doj);
                if(pst.executeUpdate()>0)
                    System.out.println("Record Saved");
                
            }
            catch(Exception ex)
            {
                System.out.println("Error in save "+ex);
            }
        }
}

public class Main
{
    public static void main(String[] args)
    {
        DBConnect1 obj = new DBConnect1();
        obj.Connect();
        obj.display();
        obj.saveData("Golu", "karnal", "cse", "2000", "2026-01-01");
        obj.DisConnect();
    }
}
