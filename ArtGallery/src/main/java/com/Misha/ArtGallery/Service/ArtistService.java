package com.Misha.ArtGallery.Service;

import com.Misha.ArtGallery.DBConnection.ArtistInterface;
import com.Misha.ArtGallery.Entity.Artist;
import com.Misha.ArtGallery.Exceptions.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArtistService {

    private final ArtistInterface artistRepository; //dependency injection

    @Autowired // some time exp
    public ArtistService(ArtistInterface artistInterface){
        this.artistRepository = artistInterface;
    }

    // Add Artist
    public Artist addArtist(Artist artist){
        return this.artistRepository.save(artist);
    }

    // Get Artist by ID
    public Artist getArtistById(long Id){
        Optional<Artist> optionalValue = this.artistRepository.findById(Id);
        return optionalValue.orElseThrow(() -> new NotFoundException("Artist with ID :" + Id + " is not found"));
    }

    // Update Artist
    public Artist updateArtist(long Id, Artist artist){
        Artist artistExists = this.getArtistById(Id);

        artistExists.setName(artist.getName());
        artistExists.setBirth_Year((artist.getBirth_Year()));
        artistExists.setNationality(artist.getNationality());
        return this.artistRepository.save(artistExists);

    }

    // Get All Artist
    public List<Artist> getAllArtist(){
        return artistRepository
                .findAll()
                .stream()
                .toList();
    }

    // Delete Artist by ID
    public void deleteArtistById(long Id){
        this.artistRepository.deleteById(Id);
    }
}
