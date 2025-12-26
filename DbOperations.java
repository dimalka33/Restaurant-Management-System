/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/File.java to edit this template
 */
package dao;

import javax.swing.JOptionPane;
import java.sql.*;
/**
 *
 * @author dimalka
 */
public class DbOperations {
    public static void setDataorDelete(String Query,String msg) {
        try{
            Connection con = ConnectionProvider.getCon();
            Statement st = con.createStatement();
            st.executeUpdate(Query);
            if(!msg.equals(""))
                JOptionPane.showMessageDialog(null, msg);
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, e, "Messege", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static ResultSet getData(String query ){
        try{
             Connection con = ConnectionProvider.getCon();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query);
             return rs;
             
        }
        catch(Exception e){
           JOptionPane.showMessageDialog(null, e, "Messege", JOptionPane.ERROR_MESSAGE); 
           return null;
        }
    }


    static ResultSet setData(String string) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
