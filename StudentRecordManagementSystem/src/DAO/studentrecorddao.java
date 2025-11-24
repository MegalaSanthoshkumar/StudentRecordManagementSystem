package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import connection.DBConnection;
import model.studentrecord;

public class studentrecorddao {

    //DBConnection con=new DBConnection();

    public boolean addStudent(studentrecord sr) throws SQLException
    {
        Connection con=new DBConnection().getConnection();
        String sname=sr.getSname();
        String course=sr.getCourse();
        int mark=sr.getMark();
       // Connection con=connection.getConnection();
        String query="insert into studentrecord(sname, course, mark) values (?,?,?)";
        PreparedStatement ps=con.prepareStatement(query);
        ps.setString(1, sname);
        ps.setString(2, course);
        ps.setInt(3, mark);
        ps.executeUpdate();        
        return true;
    }

    public void viewStudent()
    {
        try{
             Connection con=new DBConnection().getConnection();
             String query="select * from studentrecord";
             Statement s=con.createStatement();
             ResultSet rs=s.executeQuery(query);
             while(rs.next())
             {
                System.out.println(rs.getInt("sid")+"\t"+rs.getString("sname")+
                "\t"+rs.getString("course")+"\t"+rs.getInt("mark"));
             }
             rs.close();
             s.close();
             con.close();            

        }
        catch(SQLException e)
        {
            e.printStackTrace();

        }
    }

    public boolean updateStudent(int sid, int mark) throws SQLException
    {
       Connection con=new DBConnection().getConnection();
       String query="update studentrecord set mark=? where sid=?";
       PreparedStatement ps=con.prepareStatement(query);
       ps.setInt(1, mark);
       ps.setInt(2, sid);
       if(ps.executeUpdate()>0)
        return true;
       else
        return false;
        
    }

    public boolean deleteStudent(int sid) throws SQLException
    {
        Connection con=new DBConnection().getConnection();
        String query="delete from studentrecord where sid=?";
        PreparedStatement ps=con.prepareStatement(query);
        ps.setInt(1, sid);
        if(ps.executeUpdate()>0)
            return true;
        else
            return false;      
        

    }


}
