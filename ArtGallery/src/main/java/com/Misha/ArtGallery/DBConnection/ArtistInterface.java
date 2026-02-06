package com.Misha.ArtGallery.DBConnection;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Misha.ArtGallery.Entity.Artist;
import org.springframework.stereotype.Repository;

@Repository
public interface ArtistInterface extends JpaRepository<Artist, Long> {

}
