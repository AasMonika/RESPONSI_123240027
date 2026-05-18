/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lab Informatika
 */
public class DatabaseConnection {
    public static Connection connect(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManamager.getConnection();
            
        }
        return null;
    
}
