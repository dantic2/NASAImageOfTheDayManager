/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.model;

import java.time.LocalDateTime;

/**
 *
 * @author Domagoj
 */
public class NasaImage {
    private int idImage;
    private String title;
    private String description;
    private String link;
    private LocalDateTime publishedDate;
    private String mediaUrl;
    private String localPath;
    
    public NasaImage() {
    }
    
    public NasaImage(int idImage, String title, String description, String link,
                     LocalDateTime publishedDate, String mediaUrl, String localPath) {
        this.idImage = idImage;
        this.title = title;
        this.description = description;
        this.link = link;
        this.publishedDate = publishedDate;
        this.mediaUrl = mediaUrl;
        this.localPath = localPath;
    }
    
    public int getIdImage() { return idImage; }
    public void setIdImage(int idImage) { this.idImage = idImage; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLink() { return link; }
    public void setLink(String link) { this.link = link; }

    public LocalDateTime getPublishedDate() { return publishedDate; }
    public void setPublishedDate(LocalDateTime publishedDate) { this.publishedDate = publishedDate; }

    public String getMediaUrl() { return mediaUrl; }
    public void setMediaUrl(String mediaUrl) { this.mediaUrl = mediaUrl; }

    public String getLocalPath() { return localPath; }
    public void setLocalPath(String localPath) { this.localPath = localPath; }

    @Override
    public String toString() {
        return title;
    }
    
    
    
}
