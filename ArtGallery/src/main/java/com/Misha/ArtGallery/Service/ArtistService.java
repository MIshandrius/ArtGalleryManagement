package com.Misha.ArtGallery.Service;

import com.Misha.ArtGallery.DBConnection.ArtistInterface;
import com.Misha.ArtGallery.Entity.Artist;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
        if (optionalValue.isEmpty()) {
            return null;
        }
        return optionalValue.get();
    }

    // Update Artist
    public Artist updateArtist(Artist artist){
        Artist artistExists = this.getArtistById(artist.getId());
        if(artistExists == null){
            return null;
        }
        artistExists.setName(artist.getName());
        artistExists.setBirth_Year((artist.getBirth_Year()));
        artistExists.setNationality(artist.getNationality());
        return this.artistRepository.save(artistExists);

    }

    // Delete Artist by ID
    public void deleteArtistById(long Id){
        this.artistRepository.deleteById(Id);
    }
}
