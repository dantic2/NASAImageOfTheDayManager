/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.model;

import java.util.Objects;

/**
 *
 * @author Domagoj
 */
public final class Tag {
    
    private int idTag;
    private String name;
    
    public Tag() {
    }
    
    public Tag(String name) {
        this.name = name;
    }
    
    public Tag(int idTag, String name) {
        this.idTag = idTag;
        this.name = name;
    }
    
    public int getIdTag(){
        return idTag;
    }
    
    public void setIdTag(int idTag) {
        this.idTag = idTag;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return name;
    }
    
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 17 * hash + this.idTag;
        hash = 17 * hash + Objects.hashCode(this.name);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Tag other = (Tag) obj;
        if (this.idTag != other.idTag) {
            return false;
        }
        return Objects.equals(this.name, other.name);
    }   
}
