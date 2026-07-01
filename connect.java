import java.sql.*;
public class connect 
{
     public static void main (String[]args){
         try{
           Class.forName("oracle.jdbc.OracleDriver");
           Connection con = DriverManager.getConnection("jdbc.oracle:thin:@localhost:1521:orcl","system","system");
           System.out.println("connected.."+con);
           Statement st = con.createStatement();
           ResultSet rs = st.executeQuery("select * from employee");
           while(rs.next())
           {
                System.out.println(rs.getString("eno")+"  "+rs.getString("ename")+"  "+rs.getString("esal"));
           }
         } catch(Exception e) {
                  e.printStackTrace();
         }
       }
     }