import java.sql.*;
public class DemoJdbc {
    public static void main(String[] args) throws Exception {
        /*
        import package
        load and register drivers
        create connection
        create statement
        process the results
         */
        String url="jdbc:postgresql://localhost:5432/college";
        String user="postgres";
        String password="admin";
        Connection con=DriverManager.getConnection(url,user,password);
        System.out.println("Connected to PostgreSQL database");
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery("select * from marks");
//        rs.next();
//        System.out.println(rs.getString("science"));
        while(rs.next()){
            System.out.println("Science: "+rs.getInt(1)+" "+"Maths: "+rs.getInt(2)+" "+"History: "+rs.getInt(3));
        }




    }
}
