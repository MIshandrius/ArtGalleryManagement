package com.Misha.ArtGallery.Service;

import com.Misha.ArtGallery.DBConnection.ArtworkInterface;
import com.Misha.ArtGallery.Entity.Artist;
import com.Misha.ArtGallery.Entity.Artwork;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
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
    public Artwork getArtworkById(long Id){
        Optional<Artwork> optionalValue = this.artworkRepository.findById(Id);
        if (optionalValue.isEmpty()) {
            return null;
        }
        return optionalValue.get();
    }

    // Update Artwork
    public Artwork updateArtwork(long Id, Artwork artwork){
        Artwork artworkExists = this.getArtworkById(Id);

        artworkExists.setTitle(artwork.getTitle());
        artworkExists.setDescription((artwork.getDescription()));
        artworkExists.setDate_Created(artwork.getDate_Created());
        artworkExists.setArtist(artwork.getArtist());
        artworkExists.setGallery(artwork.getGallery());
        return this.artworkRepository.save(artworkExists);

    }

    // Get All Artwork
    public List<Artwork> getAllArtwork(){
        return artworkRepository
                .findAll()
                .stream()
                .toList();
    }

    // Delete by ID
    public void deleteArtworkById(long Id){
        this.artworkRepository.deleteById(Id);
    }
}
