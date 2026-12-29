package sn.isi.biblio.config;

import java.sql.Connection;

public class Constants {
    public static final String HOST = "localhost";
    public static final String USER = "biblio";
    public static final String PASSWORD = "biblio";
    public static final String DATABASE = "biblio_l3_db"; // convention: name_db
    public static final int PORT = 5432;
    public static final String URL = "jdbc:postgresql://" + HOST + ":" + PORT + "/" + DATABASE;


}