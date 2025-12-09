package config;

import java.sql.Connection;
import java.sql.DriverManager;

public class DB {
    private Connection cnx;

    public void connect(){
        String host = "localhost";
        int port = 3306;
        String user = "root";
        String password = "";
        String database = "tp_jdbc_2026_db";
        String url = "jdbc:mysql://"+host+":"+port+"/"+database;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cnx = DriverManager.getConnection(url, user, password);
            System.out.println("Connected to database successfully");
        }catch(Exception e){
            System.out.println("Error in connecting to database."+e.getMessage());
            e.printStackTrace();
        }
    }
}
