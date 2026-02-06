package com.Misha.ArtGallery.DBConnection;

import com.Misha.ArtGallery.Entity.Gallery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GalleryInterface extends JpaRepository<Gallery, Integer> {
}
