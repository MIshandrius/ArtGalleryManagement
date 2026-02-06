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
    private int Id;

    @Column(name = "Title", nullable = false)
    private String title;

    @Column(name = "Date_created")
    private int date_created;

    @Column(name = "Description", nullable = false)
    private String description;

    @Column(name = "Artist")
    private int artist_id;

    @ManyToOne
    @JoinColumn(name = "artist_id")
    private Artist artist;


//    private Artwork[] artworks = new Artwork[10];
//    private int count= 0;
//
//
//
//    public Artwork(int Id,  String title, int date_created, String description){
//        this.Id = Id;
//        this.title = title;
//        this.date_created = date_created;
//        this.description = description;
//    }
//
//    public Artwork(){
//
//    }
//
//    public void filterByDate(int minyear) {
//        for (int i = 0; i < count; i++) {
//            if (artworks[i].getDate_Created() >= minyear) {
//                System.out.println(artworks[i].date_created);
//            }
//        }
//    }
//
//    public void sortByDate_Created() {
//        for (int i = 0; i < count - 1; i++) {
//            for (int j = 0; j < count - 1; j++) {
//                if (artworks[i].date_created > artworks[j + 1].date_created) {
//                    Artwork temp = artworks[j];
//                    artworks[j] = artworks[j + 1];
//                    artworks[j + 1] = temp;
//                }
//            }
//        }
//    }
//
//    public void searchByTitle(String k) {
//        for (int i = 0; i < count; i++) {
//            if (artworks[i].getTitle().toLowerCase().contains(k.toLowerCase())) {
//                System.out.println(artworks[i].title);
//            }
//        }
//    }

    // getter and setters
    public int getId(){
        return Id;
    }
    public void setId(int Id){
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

    public int getArtist(){
        return this.artist_id;
    }
    public void setArtist(int artist_id){
        this.artist_id = artist_id;
    }
    public String toInfo(){
        return this.title + " was created in " + this.date_created;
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
