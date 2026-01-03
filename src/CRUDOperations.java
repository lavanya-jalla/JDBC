import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class CRUDOperations {
    public static void main(String[] args) throws Exception{
        //1. Loading driver class
        Class.forName("com.mysql.cj.jdbc.Driver");

        // 2.Establish connection
        String url="jdbc:mysql://localhost:3306/student";
        String uname="root";
        String pass = "";
        Connection con= DriverManager.getConnection(url,uname,pass);

        if(con!=null){
            System.out.println("Connection Established");
        }
        else{
            System.out.println("Connection not established");

        }
        //3.create stmt
        Statement st=con.createStatement();
        //create table
//        String cq="create table emp(empid int primary key,empname varchar(20),salary float)";
//        int x=st.executeUpdate(cq);
//        if(x>=0){
//            System.out.println("Table created");
//        }
//        else{
//            System.out.println("Table not created due to some technical issue");
//        }

        //insert
//        String iq="insert into emp values(101,'rakhi',40000),(102,'lava',30000),(103,'kummu',45000)";
//                int x=st.executeUpdate(iq);
//        if(x>0){
//            System.out.println(x + "recodrs are created");
//        }
        //update
//        String uq="update emp set empname='kushu' where empid=102";
//        int y=st.executeUpdate(uq);
//        if(y>0){
//            System.out.println("Updated succesfully");
//        }
        //delete

       //read
       ResultSet rs=st.executeQuery("select * from emp");
        while(rs.next()){
            System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getDouble(3));
        }
        con.close();
    }

}
