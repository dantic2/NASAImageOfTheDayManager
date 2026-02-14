/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.test;

import hr.algebra.dal.Repository;
import hr.algebra.dal.RepositoryFactory;

/**
 *
 * @author Domagoj
 */
public class RepositoryFactoryTest {
    public static void main(String[] args) {
        try {
            Repository repo = RepositoryFactory.getRepository();
            System.out.println("Repo loaded: " + repo.getClass().getName());
        } catch (Exception e) {
            System.out.println("Repo factory papar!");
        }
    }
}
