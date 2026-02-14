
package hr.algebra.rss;

/**
 *
 * @author Domagoj
 */
public enum NasaRssTag {
    ITEM("item"),
    TITLE("title"),
    LINK("link"),
    DESCRIPTION("description"),
    PUB_DATE("pubDate"),
    ENCLOSURE("enclosure");
    
    private final String name;
    
    NasaRssTag(String name) {
        this.name = name;
}
    
    public String getName() {
        return name;
    }
}