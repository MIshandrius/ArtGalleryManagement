package com.Misha.ArtGallery.Entity;

import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "Artwork")

public class Artwork {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "artwork_id", nullable = false)
    private long Id;

    @Column(name = "Title", nullable = false)
    private String title;

    @Column(name = "Date_created")
    private int date_created;

    @Column(name = "Description", nullable = false)
    private String description;

    @Column(name = "Artist")
    private long artist_id;

    @Column(name = "Gallery")
    private long gallery_id;

    @ManyToOne
    @JoinColumn(name = "artist_id")
    private Artist artist;

    @OneToOne
    @JoinColumn(name = "gallery_id")
    private Gallery gallery;


    // getter and setters
    public long getId(){
        return Id;
    }
    public void setId(long Id){
        this.Id = Id;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public int getDate_Created() {
        return date_created;
    }
    public void setDate_Created(int date_created) {
        this.date_created = date_created;
    }

    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description = description;
    }

    public long getArtist(){
        return this.artist_id;
    }
    public void setArtist(long artist_id){
        this.artist_id = artist_id;
    }

    public long getGallery(){
        return this.gallery_id;
    }
    public void setGallery(long gallery_id){
        this.gallery_id = gallery_id;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Artwork)) return false;
        Artwork p = (Artwork) o;
        return date_created == p.date_created && Objects.equals(title, p.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, date_created);
    }
}
