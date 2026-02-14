package hr.algebra.dal;

import java.io.InputStream;
import java.util.Properties;

/**
 *
 * @author Domagoj
 */

public class RepositoryFactory {

    private static final String PATH = "/config/repository.properties";
    private static final String CLASS_NAME = "CLASS_NAME";

    private static Repository repository;

    private RepositoryFactory() {
    }

    public static Repository getRepository() throws Exception {
        if (repository == null) {
            repository = createRepository();
        }
        return repository;
    }

    private static Repository createRepository() throws Exception {
        Properties props = new Properties();

        try (InputStream is = RepositoryFactory.class.getResourceAsStream(PATH)) {
            if (is == null) {
                throw new RuntimeException("Cannot find " + PATH);
            }
            props.load(is);
        }

        String fqcn = props.getProperty(CLASS_NAME);

        if (fqcn == null || fqcn.isBlank()) {
            throw new RuntimeException("Missing " + CLASS_NAME + " in " + PATH);
        }

        return (Repository) Class.forName(fqcn).getDeclaredConstructor().newInstance();
    }
}

