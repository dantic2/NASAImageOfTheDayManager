/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.test;

import hr.algebra.dal.Repository;
import hr.algebra.dal.RepositoryFactory;
import hr.algebra.model.NasaImage;
import java.time.LocalDateTime;

/**
 *
 * @author Domagoj
 */
    public class InsertImageTest {

    public static void main(String[] args) {
        try {
            Repository repo = RepositoryFactory.getRepository();

            NasaImage img = new NasaImage(
                    0,
                    "Test Image",
                    "This is a test insert from Java.",
                    "https://example.com/test-image",
                    LocalDateTime.now(),
                    "https://example.com/test.jpg",
                    "assets/test.jpg"
            );

            int id = repo.createNasaImage(img);
            System.out.println("Inserted image with ID = " + id);

        } catch (Exception e) {
            System.out.println("Insert failed!");
        }
    }
}
