import java.sql.*;
import java.sql.SQLException;

public class Retrieve {
    public static void main(String[] args) throws ClassNotFoundException {
        String url = "";
        String username = "root";
        String pass = "";
        String query = "SELECT * FROM Student";

        try{
            Class.forName("com.mysql.jdbc.driver");
            System.out.println("Driver Loaded Successfully");
        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        System.out.println();
        try{
            Connection con = DriverManager.getConnection(url, username, pass);
            System.out.println("Connection establised successfully.");
            System.out.println();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String city = rs.getString("city");

                System.out.println(id +" , "+ name + " , " + city);
                System.out.println("------------------------------");
            }

            rs.close();
            stmt.close();
            con.close();

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
