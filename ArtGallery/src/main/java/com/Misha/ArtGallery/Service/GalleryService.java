package com.Misha.ArtGallery.Service;

import com.Misha.ArtGallery.DBConnection.GalleryInterface;
import com.Misha.ArtGallery.Entity.Gallery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GalleryService {

    private GalleryInterface galleryRepository;

    @Autowired
    public GalleryService(GalleryInterface galleryInterface){
        this.galleryRepository = galleryInterface;
    }

    // Add Gallery
    public Gallery addGallery(Gallery gallery){
        return this.galleryRepository.save(gallery);
    }

    // Find Gallery by ID
    public Gallery getGalleryById(int Id){
        Optional<Gallery> optionalValue = this.galleryRepository.findById(Id);
        if(optionalValue.isEmpty()){
            return null;
        }
        return optionalValue.get();
    }

    // Delete by ID
    public void deleteGalleryById(int Id){
        this.galleryRepository.deleteById(Id);
    }
}
