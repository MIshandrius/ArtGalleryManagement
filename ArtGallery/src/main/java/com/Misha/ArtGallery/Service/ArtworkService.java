package com.Misha.ArtGallery.Service;

import com.Misha.ArtGallery.DBConnection.ArtworkInterface;
import com.Misha.ArtGallery.Entity.Artwork;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ArtworkService {
    private final ArtworkInterface artworkRepository;

    @Autowired
    public ArtworkService(ArtworkInterface artworkInterface){
        this.artworkRepository = artworkInterface;
    }

    // Add Artwork
    public Artwork addArtwork(Artwork artwork){
        return this.artworkRepository.save(artwork);
    }

    // Get Artwork by Id
    public Artwork getArtworkById(int Id){
        Optional<Artwork> optionalValue = this.artworkRepository.findById(Id);
        if (optionalValue.isEmpty()) {
            return null;
        }
        return optionalValue.get();
    }

    // Delete by ID
    public void deleteArtworkById(int Id){
        this.artworkRepository.deleteById(Id);
    }
}
