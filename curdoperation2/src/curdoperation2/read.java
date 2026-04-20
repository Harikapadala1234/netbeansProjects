package curdoperation2;
import java.sql.*;

public class read
{
	public static void main(String[] args) 
	{
	    System.out.println("Getting All Rows from a table!");
	    Connection con = null;
	    String url    =  "jdbc:mysql://localhost:3306/";
	    String db     =  "curdoperation";
	    String driver =  "com.mysql.jdbc.Driver";
	    String user   =  "root";
	    String pass   =  "root";
            try{
                Class.forName(driver).newInstance();
                con=DriverManager.getConnection(url+db,user,pass);
                try{
                    Statement st=con.createStatement();
                    ResultSet res=st.executeQuery("select * from curdoperation.employee where empid=101");
                    System.out.println("Empid"+"\t"+"EName"+"\t"+"salary"+"\t"+"email");
                    while(res.next()){
                        String empid=res.getString("empid");
                        String ename=res.getString("ename");
                        String salary=res.getString("salary");
                        String email=res.getString("email");
                        System.out.println(empid+"\t\t"+ename+"\t\t"+salary+"\t\t"+email);
                    }
                    con.close();
            }catch(SQLException se){
                System.out.println("Sql doesn't exits");
            }}catch(Exception e){
                e.printStackTrace();
            }
        }}