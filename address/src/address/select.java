package address;
import java.sql.*;

public class select
{
	public static void main(String[] args) 
	{
	    System.out.println("Getting All Rows from a table!");
	    Connection con = null;
	    String url    =  "jdbc:mysql://localhost:3306/";
	    String db     =  "address";
	    String driver =  "com.mysql.jdbc.Driver";
	    String user   =  "root";
	    String pass   =  "root";
            try{
                Class.forName(driver).newInstance();
                con=DriverManager.getConnection(url+db,user,pass);
                try{
                    Statement st=con.createStatement();
                    ResultSet res=st.executeQuery("select * from employee where dept='cse");
                    System.out.println("Empid"+"\t"+"EName"+"\t"+"Department:"+"\t"+"Phone Number");
                    while(res.next()){
                        String eid=res.getString("eid");
                        String ename=res.getString("ename");
                        String dept=res.getString("dept");
                        String phone=res.getString("phone");
                        System.out.println(eid+"\t\t"+ename+"\t\t"+dept+"\t\t"+phone);
                    }
                    con.close();
            }catch(SQLException se){
                System.out.println("Sql doesn't exits");
            }}catch(Exception e){
                e.printStackTrace();
            }
        }}