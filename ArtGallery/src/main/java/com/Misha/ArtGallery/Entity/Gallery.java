package com.Misha.ArtGallery.Entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "Gallery")

public class Gallery {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "gallery_id", nullable = false)
    private long Id;

    @Column(name = "Name")
    private String name;

    @Column(name = "Location")
    private String location;

    @Column(name = "Contact")
    private Integer contact;

    @OneToOne(mappedBy = "gallery")
    private List<Artwork> artworks = new ArrayList<>();





    // getter and setters
    public long getId(){
        return Id;
    }
    public void setId(long Id){
        this.Id = Id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getContact() {
        return contact;
    }

    public void setContact(Integer contact) {
        this.contact = contact;
    }

    public String getLocation(){
        return location;
    }

    public void setLocation(String location){
        this.location = location;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Gallery)) return false;
        Gallery p = (Gallery) o;
        return contact == p.contact && Objects.equals(name, p.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, contact, location);
    }
}
