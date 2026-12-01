import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;
class JDBC{
    public static void main(String[] args)
    {
        String url = "jdbc:mysql://localhost:3306/stud_db";
        String username = "root";
        String password = "_Araniyogi97";
        try{
        Connection con = DriverManager.getConnection(url,username,password);
         System.out.println("Database Connected");
          String query = "Select * from students";
      Statement st = con.createStatement();
      //   st.executeUpdate(query);
       //String query = "INSERT INTO students VALUES (?,?,?,?)";
       ResultSet res = st.executeQuery(query);
       while(res.next()){
        int id = res.getInt("id");
        String name = res.getString("name");
       }
       Scanner sc = new Scanner(System.in);
       int a = sc.nextInt();
       String b = sc.next();
       String c = sc.next();
       int d = sc.nextInt();
        PreparedStatement ps = con.prepareStatement(query);
       // ps.setInt(1, 102);
        //ps.setString(2,"Yogi");
        //ps.setString(3,"AI&DS");
        //ps.setInt(4,28);
         ps.setInt(1, a);
        ps.setString(2,b);
        ps.setString(3,c);
        ps.setInt(4,d);
        ps.executeUpdate();
        }
    catch (Exception e){
        System.out.println("Error!!!!!!!!!!!!");
    }
}
}*/