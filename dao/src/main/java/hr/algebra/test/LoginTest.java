package hr.algebra.test;

import hr.algebra.dal.Repository;
import hr.algebra.dal.RepositoryFactory;
import hr.algebra.model.AppUser;

public class LoginTest {

    public static void main(String[] args) {
        try {
            Repository repo = RepositoryFactory.getRepository();

            int type = repo.checkUser(new AppUser("admin", "admin"));
            System.out.println("Login result: " + type); // očekuj 1

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
