package hr.algebra.test;

import hr.algebra.dal.Repository;
import hr.algebra.dal.RepositoryFactory;
import hr.algebra.model.NasaImage;
import java.util.List;

public class SelectImagesTest {

    public static void main(String[] args) {
        try {
            Repository repo = RepositoryFactory.getRepository();
            List<NasaImage> images = repo.selectNasaImages();

            System.out.println("Images in DB: " + images.size());

            // ispiši prvih 3 naslova (ako postoje)
            for (int i = 0; i < Math.min(3, images.size()); i++) {
                System.out.println((i + 1) + ") " + images.get(i).getTitle());
            }

        } catch (Exception e) {
            System.out.println("Select failed!");
        }
    }
}
