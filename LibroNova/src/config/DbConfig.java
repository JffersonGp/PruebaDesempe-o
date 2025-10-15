package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;



public class DbConfig {

    private static final String PROPERFIES_FILE = "properties.database";
    private static Properties properties = new Properties();

    static {
        loadProperties();
    }

    private static void loadProperties(){
        try(FileInputStream fis = new FileInputStream(PROPERFIES_FILE)){
            properties.load(fis);
        }catch (IOException e){
            System.out.println("Error leyendo propiedades de base de datos: " + e.getMessage());
        }
    }

    public static Connection getConnection()throws SQLException{
        String url = properties.getProperty("DB_URL");
        String userName = properties.getProperty("DB_USERNAME");
        String password = properties.getProperty("g0tIFJEQsKHm5$34Pxu1");

        return DriverManager.getConnection(url, userName, password);
    }
}
