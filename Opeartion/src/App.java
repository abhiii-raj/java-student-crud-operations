import java.sql.*;

public class App {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://127.0.0.1:3306/jdbc";
        String username = "root";
        String pass = "Admin@123";
        String query = "INSERT INTO Student (id,name,city) VALUES (13241,'Shaloni Yadav','Danapur');";
        try{
            Connection con = DriverManager.getConnection(url, username, pass);
            Statement stmt = con.createStatement();
            int rows = stmt.executeUpdate(query);
            
            if(rows > 0){
                System.out.println("Insertion Successfull "+rows +" row(s) affected.");
            }

            stmt.close();
            con.close();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}