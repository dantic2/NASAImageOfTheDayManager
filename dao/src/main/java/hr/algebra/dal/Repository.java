package hr.algebra.dal;

import hr.algebra.model.AppUser;
import hr.algebra.model.NasaImage;
import hr.algebra.model.Tag;
import java.util.List;
import java.util.Optional;

public interface Repository {
    
    int createUser(AppUser user) throws Exception;
    int checkUser(AppUser user) throws Exception;
    Optional<AppUser> selectUser(String username) throws Exception;
    
    int createNasaImage(NasaImage image) throws Exception;       
    void createNasaImages(List<NasaImage> images) throws Exception; 
    void updateNasaImage(int id, NasaImage data) throws Exception;
    void deleteNasaImage(int id) throws Exception;

    List<NasaImage> selectNasaImages() throws Exception;
    void deleteAllData() throws Exception;
    
    
    //TAG
    int createTag(Tag tag) throws Exception;
    List<Tag> selectTags() throws Exception;
    void deleteTag(int idTag) throws Exception;
    
    //Relation iamge-tag
    void addTagToImage(int idImage, int idTag) throws Exception;
    void removeTagFromImage(int idImage, int idTag) throws Exception;
    List<Tag> selectTagsForImage(int idImage) throws Exception;
}
