/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.test;

import hr.algebra.dal.sql.DataSourceSingleton;
import java.sql.Connection;

/**
 *
 * @author Domagoj
 */
public class ConnectionTest {

    public static void main(String[] args) {
        try (Connection con = DataSourceSingleton.getConnection()) {
            System.out.println("Connected to DB!");
            System.out.println("AutoCommit = " + con.getAutoCommit());
        } catch (Exception e) {
            System.out.println("Connection failed!");
            //e.printStackTrace();
        }
    }
}
