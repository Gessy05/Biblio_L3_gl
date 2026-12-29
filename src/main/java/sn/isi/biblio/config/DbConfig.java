package sn.isi.biblio.config;

import java.sql.*;

public class DbConfig {
    private Connection cnx; // permet d'etablir la connexion à la db
    private PreparedStatement pstm; // permet de créer des requetes préparées
    private ResultSet rs; // resultat des requetes de type SELECT
    private int ok; // pour les requetes de type mise à jour (INSERT UPDATE DELETE)

    private void connect(){
        try{
            Class.forName("org.postgresql.Driver"); // con.jdbc.cj.mysql.Driver pour mysql
            // ouverture de la connexion
            cnx = DriverManager.getConnection(
                    Constants.URL,
                    Constants.USER,
                    Constants.PASSWORD
            );
            IO.println("Connexion réussie");
        }catch (SQLException | ClassNotFoundException e){
            e.printStackTrace();
        }
    }

    public void initPrepar(String sql){ // ouverture de la connexion et preparation de la requete
        try{
            connect();
            pstm = cnx.prepareStatement(sql);
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ResultSet executeSelect(){ // execute les requetes select
        rs = null;
        try{
            rs = pstm.executeQuery();
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return rs;
    }

    public int executeMAJ(){ // execute les requetes de type maj
        try{
            ok = pstm.executeUpdate();
        }catch (SQLException e) {
            e.printStackTrace();
        }
        return ok;
    }

    public void close(){
        try{
            if(cnx != null) cnx.close();
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PreparedStatement getPstm() {
        return pstm;
    }
}
