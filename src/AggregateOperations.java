import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class AggregateOperations {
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

        //4.Execute queires
        String query="select count(*),min(stipend),max(stipend),sum(stipend),avg(stipend) from stud";
        ResultSet rs=st.executeQuery(query);

        //process
        while(rs.next()){
//            System.out.println(rs.getString(1)+" "+rs.getInt(2)+" "+rs.getString(3)+" " +rs.getDouble(4)+" "+rs.getDouble(4));
            System.out.println("Count of records: " +rs.getInt(1));
            System.out.println("MIn of records: " +rs.getDouble(2));
            System.out.println("Max of records: " +rs.getDouble(3));
            System.out.println("Sum of records: " +rs.getDouble(4));
            System.out.println("Average of records: " +rs.getInt(5));

        }

        //close connection
        con.close();
    }
}
