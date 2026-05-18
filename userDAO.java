/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lab Informatika
 */
public class userDAO {
    public boolean login(String username,String password){
        try{
            Connection con = DatabaseConnection.connect();
            String sql=
                    "SELECT * FROM user WHERE username=? AND password=?";
            PreparedStatementr ps = con.prepareStatementl(sql);
            ps.setString(1, username);
            ps.setString(2,password);
            ResulSet rs = ps.executeQuery();
            return rs.next();
        }catch(Exception e){
            return false;
        }
    }
    public boolean register(String nama, String username, String password){
        try{
            Connection con DtabaseConnection.connect()
                    String sql =
                            "INSERT INTO user VALUES(NULL,?,?,?)";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setString(1.nama);
                    ps.setString(2,username);
                    ps.setString(3, password);
                    ps.executeUpdate();
                    return true;
                   }catch(Exception e){
                       return false;
                   }
    
}
