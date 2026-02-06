package com.Misha.ArtGallery.DBConnection;

import com.Misha.ArtGallery.Entity.Artwork;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArtworkInterface extends JpaRepository<Artwork, Integer> {
}
