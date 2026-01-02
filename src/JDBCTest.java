
import java.sql.*;
public class JDBCTest{
    public static void main(String[] args) throws Exception{
        //1. Loading driver class
        Class.forName("com.mysql.cj.jdbc.Driver");

        // 2.Establish connection
        String url="jdbc:mysql://localhost:3306/student";
        String uname="root";
        String pass = "";
        Connection con=DriverManager.getConnection(url,uname,pass);

        if(con!=null){
            System.out.println("Connection Established");
        }
        else{
            System.out.println("Connection not established");

        }
        //3.create stmt
        Statement st=con.createStatement();

        //4.Execute queires
        String query="select * from person";
        ResultSet rs=st.executeQuery(query);

        //process
        while(rs.next()){
            System.out.println(rs.getString(1)+" "+rs.getInt(3)+" "+rs.getInt(4));
        }
        //close connection
        con.close();
    }
}