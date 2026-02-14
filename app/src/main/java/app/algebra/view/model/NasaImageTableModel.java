/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app.algebra.view.model;

import hr.algebra.model.NasaImage;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Domagoj
 */
public class NasaImageTableModel extends AbstractTableModel {
    
    private static final String[] COLUMN_NAMES = {"ID", "Title", "Published", "Link"};
    
    private List<NasaImage> images;
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    
    public NasaImageTableModel(List<NasaImage> images) {
        this.images = images;
    }
    
    public void setImages(List<NasaImage> images) {
        this.images = images;
        fireTableDataChanged();
    }
    
    public NasaImage getImageAt(int row) {
        return images.get(row);
    }
    
    @Override
    public int getRowCount() {
        return images == null ? 0 : images.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMN_NAMES.length;
    }
    
    @Override
    public String getColumnName(int column) {
        return COLUMN_NAMES[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        NasaImage img = images.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> img.getIdImage();
            case 1 -> img.getTitle();
            case 2 ->
                img.getPublishedDate() != null ? img.getPublishedDate().format(fmt) : "";
            case 3 ->
                img.getLink();
            default ->
                "";
        };
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return switch (columnIndex) {
            case 0 ->
                Integer.class; // ID
            default ->
                String.class; // ostalo
        };
    }
}
