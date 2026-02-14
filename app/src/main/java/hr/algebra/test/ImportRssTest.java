/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.test;

import hr.algebra.dal.Repository;
import hr.algebra.dal.RepositoryFactory;
import hr.algebra.model.NasaImage;
import hr.algebra.rss.NasaRssParser;
import java.util.List;

/**
 *
 * @author Domagoj
 */
public class ImportRssTest {

    public static void main(String[] args) {
        try {
            Repository repo = RepositoryFactory.getRepository();

            NasaRssParser parser = new NasaRssParser();
            List<NasaImage> images = parser.parse();

            System.out.println("Parsed items: " + images.size());

            int inserted = 0;

            for (NasaImage img : images) {
                try {
                    repo.createNasaImage(img);
                    inserted++;
                } catch (Exception ex) {
                    // ako si stavio UNIQUE na Link, duplikati će failati - to je OK
                    // System.out.println("Skip (maybe duplicate link): " + img.getLink());
                }
            }

            System.out.println("Inserted: " + inserted);
            System.out.println("DB count now: " + repo.selectNasaImages().size());

        } catch (Exception e) {
            System.out.println("❌ Import failed!");
            e.printStackTrace();
        }
    }
}
