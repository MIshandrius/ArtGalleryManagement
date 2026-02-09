package com.Misha.ArtGallery.Entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;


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



}
