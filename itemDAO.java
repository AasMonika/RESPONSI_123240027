/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lab Informatika
 */
public class itemDAO {
    Public boolean login(String username, String password){
        try{
            Conecction con = DatabaseConnection.connect():
            String sql =
                    "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement ps  con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        }catch(Exception e){
            return false;
        }
    }
    public boolean registe(String nama,
            String username, String password){
      
        try{
            
        }
    }
    
    
}
