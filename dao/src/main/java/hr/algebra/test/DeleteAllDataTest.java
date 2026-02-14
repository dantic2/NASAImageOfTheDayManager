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
public class DeleteAllDataTest {

    public static void main(String[] args) {
        try {
            Repository repo = RepositoryFactory.getRepository();

            repo.deleteAllData();
            System.out.println("deleteAllData executed.");

            int count = repo.selectNasaImages().size();
            System.out.println("Images in DB after delete: " + count);

        } catch (Exception e) {
            System.out.println("deleteAllData failed!");
        }
    }
}