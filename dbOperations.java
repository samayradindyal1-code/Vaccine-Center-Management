/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package DBconnectivity;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


class tbEmployee
{
    DBConnect1 connect;
    PreparedStatement pst;
    ResultSet rst;

    public tbEmployee() 
    {
        connect = new DBConnect1();
    }
    void saveEmployee(String empName, String empAdd, String email, String phone, String Salary, String DOJ, String depart)
    {
        connect.Connect();
        try
        {
            pst = connect.con.prepareCall("{call prcInsertEmployee(?,?,?,?,?,?,?)}");
            pst.setString(1, empName);
            pst.setString(2, empAdd);
            pst.setString(3, email);
            pst.setString(4, phone);
            pst.setDouble(5, Double.parseDouble(Salary));
            pst.setString(6, DOJ);
            pst.setString(7, depart);
            if(pst.execute()==false) //execute procedure return false for ins/del/upd statements
                if(pst.getUpdateCount()>0)
                {
                    System.out.println("Record Saved");
                }            
        }   
        catch(Exception ex)
        {
            System.out.println("Error in Save Procedure "+ex);
        }
        connect.DisConnect();
    }
     void updateEmployee(String empID,String empName, String empAdd, String email, String phone, String Salary, String DOJ, String depart)
    {
        connect.Connect();
        try
        {
            pst = connect.con.prepareCall("{call prcUpdateEmployee(?,?,?,?,?,?,?,?)}");
            pst.setLong(1, Long.parseLong(empID));
            pst.setString(2, empName);
            pst.setString(3, empAdd);
            pst.setString(4, email);
            pst.setString(5, phone);
            pst.setDouble(6, Double.parseDouble(Salary));
            pst.setString(7, DOJ);
            pst.setString(8, depart);
            if(pst.execute()==false) //execute procedure return false for ins/del/upd statements
                if(pst.getUpdateCount()>0)
                {
                    System.out.println("Record Updated");
                }            
        }   
        catch(Exception ex)
        {
            System.out.println("Error in Update Procedure "+ex);
        }
        connect.DisConnect();
    }
    //method to delete a record
    void showReport(String fromDate, String toDate )
    {
        connect.Connect();
        try
        {
            pst = connect.con.prepareStatement("Select * from tbEmployee where DOJ>=? and DOJ<=?");
            pst.setString(1, fromDate);
            pst.setString(2, toDate);
            rst=pst.executeQuery();
            while(rst.next())
            {
                System.out.println("EmpID ="+rst.getString(1));
                System.out.println("EmpName ="+rst.getString(2));
                System.out.println("EmpAddress ="+rst.getString(3));
            }
            rst.close();
        }
        catch(Exception ex)
        {
            System.out.println("Error in showing report "+ex);
        }
        connect.DisConnect();
    }
}
    
public class dbOperations {
     public static void main(String[] args) {
        tbEmployee obj = new tbEmployee();
        // obj.saveEmployee("Harmeet", "Faridabad", "Boss_harmeet@viralwebtech@gmail.com", "9898980077", "45000", "2026-01-02", "Development");
        obj.showReport("2025-01-03", "2026-04-01");
    }
    
}
