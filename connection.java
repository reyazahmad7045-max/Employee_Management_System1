/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package connection;
import java.sql.*;
public class connection {
  static java.sql.Connection con=null;
public static java.sql.Connection con()
{
    try
    {
        Class.forName("oracle.jdbc.driver.OracleDriver");
String url="jdbc:oracle:thin:@localhost:1521:xe";
java.sql.Connection cn= DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "system");
        System.out.println("connection created");
    }
    catch(ClassNotFoundException | SQLException e)
    {}
    return con;
}

}

