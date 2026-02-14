/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.config;

import java.io.InputStream;
import java.util.Properties;

/**
 *
 * @author Domagoj
 */
import java.io.InputStream;
import java.util.Properties;

public class ConfigTest {

    public static void main(String[] args) {

        Properties props = new Properties();

        try (InputStream is =
                ConfigTest.class.getResourceAsStream("/config/db.properties")) {

            if (is == null) {
                System.out.println("db.properties nije pronadjen!");
                return;
            }

            props.load(is);

            System.out.println("db.properties ucitan!");
            System.out.println("SERVER_NAME = " + props.getProperty("SERVER_NAME"));
            System.out.println("DATABASE_NAME = " + props.getProperty("DATABASE_NAME"));
            System.out.println("USER = " + props.getProperty("USER"));

        } catch (Exception e) {
        }
    }
}

