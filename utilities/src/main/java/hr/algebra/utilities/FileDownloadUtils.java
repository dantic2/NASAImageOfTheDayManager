/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.utilities;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.*;

/**
 *
 * @author Domagoj
 */
public class FileDownloadUtils {
    public static final String ASSETS_DIR = "assets";

    private FileDownloadUtils() { 
    }
        
    public static Path ensureAssetsDir() throws Exception {
        Path dir = Paths.get(ASSETS_DIR);
        
        if (Files.notExists(dir)) {
            Files.createDirectories(dir);
        }
        
        return dir;
}
    
public static String downloadToAssets(String fileUrl, String fileName) throws Exception {
    Path assets = ensureAssetsDir();
    Path target = assets.resolve(fileName);
    
    HttpURLConnection con = (HttpURLConnection) new URL (fileUrl).openConnection();
    con.setRequestMethod("GET");
    con.setConnectTimeout(10000);
    con.setReadTimeout(20000);
    
    try (InputStream is = con.getInputStream()){
        Files.copy(is, target, StandardCopyOption.REPLACE_EXISTING);
    } finally {
        con.disconnect();
    }
    
    return ASSETS_DIR + "/" + fileName;
}

public static String safeFileNameFromUrl(String url) {
        // uzmi zadnji dio stringa i makni znakove 
        String name = url.substring(url.lastIndexOf('/') + 1);
        return name.replaceAll("[^a-zA-Z0-9._-]", "_");
    }
    
}
