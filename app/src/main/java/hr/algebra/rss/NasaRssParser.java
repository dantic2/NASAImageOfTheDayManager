package hr.algebra.rss;

import hr.algebra.factory.ParserFactory;
import hr.algebra.factory.UrlConnectionFactory;
import hr.algebra.model.NasaImage;
import hr.algebra.utilities.FileDownloadUtils;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.events.*;

import org.w3c.dom.*;


public class NasaRssParser {

    public static final String FEED_URL = "https://www.nasa.gov/feeds/iotd-feed/";

    private static final DateTimeFormatter RSS_DATE =
            DateTimeFormatter.RFC_1123_DATE_TIME; 

    public List<NasaImage> parse() throws Exception {
    HttpURLConnection con = UrlConnectionFactory.getHttpUrlConnection(FEED_URL);
    try (InputStream is = con.getInputStream()) {
        return parse(is);
    } finally {
        con.disconnect();
    }
}
    
    public List<NasaImage> parse(InputStream is) throws Exception {
    XMLEventReader reader = ParserFactory.createStaxParser(is);
    List<NasaImage> images = new ArrayList<>();

    boolean inItem = false;
    String title = null, link = null, description = null, pubDate = null, mediaUrl = null;

    while (reader.hasNext()) {
        XMLEvent event = reader.nextEvent();

        if (event.isStartElement()) {
            StartElement start = event.asStartElement();
            String qName = start.getName().getLocalPart();

            if (qName.equals(NasaRssTag.ITEM.getName())) {
                inItem = true;
                title = link = description = pubDate = mediaUrl = null;
                continue;
            }

            if (!inItem) continue;

            if (qName.equals(NasaRssTag.TITLE.getName())) {
                title = readCharacters(reader);
            } else if (qName.equals(NasaRssTag.LINK.getName())) {
                link = readCharacters(reader);
            } else if (qName.equals(NasaRssTag.DESCRIPTION.getName())) {
                description = readCharacters(reader);
            } else if (qName.equals(NasaRssTag.PUB_DATE.getName())) {
                pubDate = readCharacters(reader);
            } else if (qName.equals(NasaRssTag.ENCLOSURE.getName())) {
                Attribute urlAttr = start.getAttributeByName(javax.xml.namespace.QName.valueOf("url"));
                if (urlAttr != null) mediaUrl = urlAttr.getValue();
            }

        } else if (event.isEndElement()) {
            EndElement end = event.asEndElement();
            String qName = end.getName().getLocalPart();

            if (qName.equals(NasaRssTag.ITEM.getName())) {
                inItem = false;

                LocalDateTime published = null;
                if (pubDate != null && !pubDate.isBlank()) {
                    ZonedDateTime zdt = ZonedDateTime.parse(pubDate.trim(), RSS_DATE);
                    published = zdt.withZoneSameInstant(ZoneId.systemDefault()).toLocalDateTime();
                }

                String localPath = null;
                if (mediaUrl != null && !mediaUrl.isBlank()) {
                    String fileName = FileDownloadUtils.safeFileNameFromUrl(mediaUrl);
                    localPath = FileDownloadUtils.downloadToAssets(mediaUrl, fileName);
                }

                images.add(new NasaImage(0, title, description, link, published, mediaUrl, localPath));
            }
        }
    }

    return images;
    }

     private String readCharacters(XMLEventReader reader) throws Exception {
        XMLEvent event = reader.nextEvent();
        if (event.isCharacters()) {
            return event.asCharacters().getData();
        }
        return "";
    }
}