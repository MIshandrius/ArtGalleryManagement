package com.Misha.ArtGallery.Entity;

import jakarta.persistence.*;
import com.Misha.ArtGallery.Entity.Artwork;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "artist")
public class Artist {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "artist_id", nullable = false)
    private long Id;

    @Column(name = "Full_name", nullable = false)
    private String name;

    @Column(name = "Birth_year")
    private int birth_year;

    @Column(name = "Nationality")
    private String nationality;

    @OneToMany(mappedBy = "artist")
    private List<Artwork> artworks = new ArrayList<>();

//    private Artist[] artists = new Artist[5];
//    private int count = 0;
//
//
//
//    public Artist( String name, int birth_year, String nationality){
//        this.name = name;
//        this.birth_year = birth_year;
//        this.nationality = nationality;
//    }
//
//    public Artist() {
//
//    }
////
//
//    public void filterByBirth(int minyear) {
//        for (int i = 0; i < count; i++) {
//            if (artists[i].getBirth_Year() >= minyear) {
//                System.out.println(artists[i].birth_year);
//            }
//        }
//    }
//
//    public void sortByBirth_Year() {
//        for (int i = 0; i < count - 1; i++) {
//            for (int j = 0; j < count - 1; j++) {
//                if (artists[i].birth_year > artists[j + 1].birth_year) {
//                    Artist temp = artists[j];
//                    artists[j] = artists[j + 1];
//                    artists[j + 1] = temp;
//                }
//            }
//        }
//    }
//
//    public void searchByName(String k) {
//        for (int i = 0; i < count; i++) {
//            if (artists[i].getName().toLowerCase().contains(k.toLowerCase())) {
//                System.out.println(artists[i].name);
//            }
//        }
//    }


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

    public int getBirth_Year() {
        return birth_year;
    }

    public void setBirth_Year(int birth_year) {
        this.birth_year = birth_year;
    }

    public String getNationality(){
        return nationality;
    }
    public void setNationality(String nationality){
        this.nationality = nationality;
    }


//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof Artist)) return false;
//        Artist p = (Artist) o;
//        return birth_year == p.birth_year && Objects.equals(name, p.name);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(name, birth_year, nationality);
//    }


}
