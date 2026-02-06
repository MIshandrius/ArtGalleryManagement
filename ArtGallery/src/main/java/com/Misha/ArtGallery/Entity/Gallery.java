package com.Misha.ArtGallery.Entity;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "Gallery")

public class Gallery {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "gallery_id", nullable = false)
    private int Id;

    @Column(name = "Name", nullable = false)
    private String name;

    @Column(name = "Location", nullable = false)
    private String location;

    @Column(name = "Contact")
    private int contact;



//    private Gallery[] galleries = new Gallery[5];
//    private int count = 0;
//
//
//
//    public Gallery(int Id, String name, String location, int contact){
//        this.Id = Id;
//        this.name = name;
//        this.location = location;
//        this.contact = contact;
//    }
//
//    public Gallery() {
//
//    }
//
//
//    public void addGallery(Gallery a){
//        if(count < galleries.length){
//            galleries[count] = a;
//            count++;
//        }
//    }
//
//    public void filterByContact(int con) {
//        for (int i = 0; i < count; i++) {
//            if (galleries[i].getContact() >= con) {
//                System.out.println(galleries[i].contact);
//            }
//        }
//    }
//
//    public void sortByContact() {
//        for (int i = 0; i < count - 1; i++) {
//            for (int j = 0; j < count - 1; j++) {
//                if (galleries[i].contact > galleries[j + 1].contact) {
//                    Gallery temp = galleries[j];
//                    galleries[j] = galleries[j + 1];
//                    galleries[j + 1] = temp;
//                }
//            }
//        }
//    }
//
//    public void searchByName(String k) {
//        for (int i = 0; i < count; i++) {
//            if (galleries[i].getName().toLowerCase().contains(k.toLowerCase())) {
//                System.out.println(galleries[i].name);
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
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getContact() {
        return contact;
    }

    public void setContact(int contact) {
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
