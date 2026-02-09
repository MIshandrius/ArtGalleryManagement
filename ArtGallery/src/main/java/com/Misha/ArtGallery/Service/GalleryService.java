package com.Misha.ArtGallery.Service;

import com.Misha.ArtGallery.DBConnection.GalleryInterface;
import com.Misha.ArtGallery.Entity.Artwork;
import com.Misha.ArtGallery.Entity.Gallery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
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
    public Gallery getGalleryById(long Id){
        Optional<Gallery> optionalValue = this.galleryRepository.findById(Id);
        if(optionalValue.isEmpty()){
            return null;
        }
        return optionalValue.get();
    }

    // Get All Gallery
    public List<Gallery> getAllGallery(){
        return galleryRepository
                .findAll()
                .stream()
                .toList();
    }

    // Update Gallery
    public Gallery updateGallery(long Id, Gallery gallery){
        Gallery galleryExists = this.getGalleryById(Id);

        galleryExists.setName(galleryExists.getName());
        galleryExists.setContact((galleryExists.getContact()));
        galleryExists.setLocation(galleryExists.getLocation());
        return this.galleryRepository.save(galleryExists);

    }

    // Delete by ID
    public void deleteGalleryById(long Id){
        this.galleryRepository.deleteById(Id);
    }
}
