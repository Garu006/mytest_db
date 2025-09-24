package util;

import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    //JDBC CON SQL SERVER
    private static final String URl = "jdbc:sqlserver://localhost:1432/dbtest;databaseName=dbtest;encrypt=true;trueServerCertificate=true";
    private static final String USER = "sa";
    private static final String PASSWORD = "123";


    private static Connection get() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
