/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.dal.sql;

import hr.algebra.dal.Repository;
import hr.algebra.model.AppUser;
import hr.algebra.model.NasaImage;
import hr.algebra.model.Tag;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.sql.Types;
import java.util.Optional;

/**
 *
 * @author Domagoj
 */
public class SqlRepository implements Repository {

    private static final String USERNAME = "Username";
    private static final String PASSWORD = "Password";
    private static final String ID_USER = "IdUser";
    private static final String ROLE = "Role";

    // procedure
    private static final String CREATE_USER = "{ call createUser(?, ?, ?) }";
    private static final String CHECK_USER = "{ call selectUserByCredentials(?, ?) }";
    private static final String SELECT_USER = "{ call selectUser(?) }";

    private static final String SELECT_NASA_IMAGES = "{ call selectNasaImages }";
    private static final String CREATE_NASA_IMAGE = "{ call createNasaImage(?, ?, ?, ?, ?, ?, ?) }";
    private static final String DELETE_ALL_DATA = "{ call deleteAllData }";
    private static final String DELETE_NASA_IMAGE = "{ call deleteNasaImage(?) }";
    private static final String UPDATE_NASA_IMAGE = "{ call updateNasaImage(?, ?, ?, ?, ?, ?) }";

    private static final String CREATE_TAG = "{ call createTag(?, ?)}";
    private static final String SELECT_TAGS = "{ call selectTags }";
    private static final String DELETE_TAG = "{ call deleteTag(?)}";
    private static final String ADD_TAG_TO_IMAGE = "{ call addTagToImage(?, ?) }";
    private static final String REMOVE_TAG_FROM_IMAGE = "{ call removeTagFromImage(?, ?) }";
    private static final String SELECT_TAGS_FOR_IMAGE = "{ call selectTagsForImage(?) }";

    // stupci
    private static final String ID_IMAGE = "IdImage";
    private static final String TITLE = "Title";
    private static final String DESCRIPTION = "Description";
    private static final String LINK = "Link";
    private static final String PUBLISHED_DATE = "PublishedDate";
    private static final String MEDIA_URL = "MediaUrl";
    private static final String LOCAL_PATH = "LocalPath";
    private static final String ID_TAG = "IdTag";
    private static final String TAG_NAME = "Name";

    @Override
    public int createUser(AppUser user) throws Exception {
        try (Connection con = DataSourceSingleton.getConnection(); CallableStatement stmt = con.prepareCall(CREATE_USER)) {

            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getPassword());
            stmt.registerOutParameter(3, Types.INTEGER);

            stmt.executeUpdate();
            return stmt.getInt(3);
        }
    }

    @Override
    public int checkUser(AppUser user) throws Exception {
        try (Connection con = DataSourceSingleton.getConnection(); CallableStatement stmt = con.prepareCall(CHECK_USER)) {

            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getPassword());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String role = rs.getString(ROLE);
                    return "ADMIN".equalsIgnoreCase(role) ? 1 : 0;
                }
            }
            return -1; // nije pronadjen
        }
    }

    @Override
    public Optional<AppUser> selectUser(String username) throws Exception {
        try (Connection con = DataSourceSingleton.getConnection(); CallableStatement stmt = con.prepareCall(SELECT_USER)) {

            stmt.setString(1, username);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    AppUser u = new AppUser(
                            rs.getInt(ID_USER),
                            rs.getString(USERNAME),
                            rs.getString(PASSWORD),
                            rs.getString(ROLE)
                    );
                    return Optional.of(u);

                }
            }
            return Optional.empty();
        }
    }

    @Override
    public List<NasaImage> selectNasaImages() throws Exception {
        List<NasaImage> images = new ArrayList<>();

        try (Connection con = DataSourceSingleton.getConnection(); CallableStatement stmt = con.prepareCall(SELECT_NASA_IMAGES); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt(ID_IMAGE);
                String title = rs.getString(TITLE);
                String desc = rs.getString(DESCRIPTION);
                String link = rs.getString(LINK);

                Timestamp ts = rs.getTimestamp(PUBLISHED_DATE);
                LocalDateTime published = ts != null ? ts.toLocalDateTime() : null;

                String mediaUrl = rs.getString(MEDIA_URL);
                String localPath = rs.getString(LOCAL_PATH);

                images.add(new NasaImage(id, title, desc, link, published, mediaUrl, localPath));
            }
        }

        return images;
    }

    @Override
    public int createNasaImage(NasaImage image) throws Exception {

        try (Connection con = DataSourceSingleton.getConnection(); CallableStatement stmt = con.prepareCall(CREATE_NASA_IMAGE)) {

            stmt.setString(1, image.getTitle());
            stmt.setString(2, image.getDescription());
            stmt.setString(3, image.getLink());

            if (image.getPublishedDate() != null) {
                stmt.setTimestamp(4, Timestamp.valueOf(image.getPublishedDate()));
            } else {
                stmt.setNull(4, Types.TIMESTAMP);
            }

            stmt.setString(5, image.getMediaUrl());
            stmt.setString(6, image.getLocalPath());

            stmt.registerOutParameter(7, Types.INTEGER);

            stmt.executeUpdate();

            int id = stmt.getInt(7);
            image.setIdImage(id);
            return id;
        }
    }

    @Override
    public void deleteAllData() throws Exception {

        try (Connection con = DataSourceSingleton.getConnection(); CallableStatement stmt = con.prepareCall(DELETE_ALL_DATA)) {

            stmt.executeUpdate();
        }
    }

    @Override
    public void createNasaImages(List<NasaImage> images) throws Exception {
        for (NasaImage img : images) {
            createNasaImage(img);
        }
    }

    @Override
    public void updateNasaImage(int id, NasaImage data) throws Exception {
        try (Connection con = DataSourceSingleton.getConnection(); CallableStatement stmt = con.prepareCall(UPDATE_NASA_IMAGE)) {

            stmt.setInt(1, id);
            stmt.setString(2, data.getTitle());
            stmt.setString(3, data.getDescription());

            if (data.getPublishedDate() != null) {
                stmt.setTimestamp(4, Timestamp.valueOf(data.getPublishedDate()));
            } else {
                stmt.setNull(4, Types.TIMESTAMP);
            }

            stmt.setString(5, data.getMediaUrl());
            stmt.setString(6, data.getLocalPath());

            stmt.executeUpdate();
        }
    }

    @Override
    public void deleteNasaImage(int id) throws Exception {
        try (Connection con = DataSourceSingleton.getConnection(); CallableStatement stmt = con.prepareCall(DELETE_NASA_IMAGE)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    @Override
    public int createTag(Tag tag) throws Exception {
        try (Connection con = DataSourceSingleton.getConnection(); CallableStatement stmt = con.prepareCall(CREATE_TAG)) {

            stmt.setString(1, tag.getName());
            stmt.registerOutParameter(2, Types.INTEGER);

            stmt.executeUpdate();

            int id = stmt.getInt(2);
            tag.setIdTag(id);
            return id;
        }
    }

    @Override
    public List<Tag> selectTags() throws Exception {
        List<Tag> tags = new ArrayList<>();

        try (Connection con = DataSourceSingleton.getConnection(); CallableStatement stmt = con.prepareCall(SELECT_TAGS); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                tags.add(new Tag(
                        rs.getInt(ID_TAG),
                        rs.getString(TAG_NAME)
                ));
            }
        }

        return tags;
    }

    @Override
    public void deleteTag(int idTag) throws Exception {
        try (Connection con = DataSourceSingleton.getConnection(); CallableStatement stmt = con.prepareCall(DELETE_TAG)) {

            stmt.setInt(1, idTag);
            stmt.executeUpdate();
        }
    }

    @Override
    public void addTagToImage(int idImage, int idTag) throws Exception {
        try (Connection con = DataSourceSingleton.getConnection(); CallableStatement stmt = con.prepareCall(ADD_TAG_TO_IMAGE)) {

            stmt.setInt(1, idImage);
            stmt.setInt(2, idTag);
            stmt.executeUpdate();
        }
    }

    @Override
    public void removeTagFromImage(int idImage, int idTag) throws Exception {
        try (Connection con = DataSourceSingleton.getConnection(); CallableStatement stmt = con.prepareCall(REMOVE_TAG_FROM_IMAGE)) {

            stmt.setInt(1, idImage);
            stmt.setInt(2, idTag);
            stmt.executeUpdate();
        }
    }

    @Override
    public List<Tag> selectTagsForImage(int idImage) throws Exception {
        List<Tag> tags = new ArrayList<>();

        try (Connection con = DataSourceSingleton.getConnection(); CallableStatement stmt = con.prepareCall(SELECT_TAGS_FOR_IMAGE)) {

            stmt.setInt(1, idImage);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    tags.add(new Tag(
                            rs.getInt(ID_TAG),
                            rs.getString(TAG_NAME)
                    ));
                }
            }
        }

        return tags;
    }

}
