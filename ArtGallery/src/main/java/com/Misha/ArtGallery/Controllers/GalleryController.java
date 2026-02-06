package com.Misha.ArtGallery.Controllers;

import com.Misha.ArtGallery.Entity.Gallery;
import com.Misha.ArtGallery.Service.GalleryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/gallery")
public class GalleryController {

    private final GalleryService galleryService;
    @Autowired
    public GalleryController(GalleryService galleryService){
        this.galleryService = galleryService;
    }
    @GetMapping("/{idX}")
    public Gallery getGalleryById(@RequestParam int Id){
        return this.galleryService.getGalleryById(Id);
    }

    @PostMapping("/add")
    public Gallery addGallery(@RequestBody Gallery gallery){
        return this.galleryService.addGallery(gallery);
    }

    @DeleteMapping("delete_gallery")
    public void deleteGalleryById(@PathVariable int Id){
        this.galleryService.deleteGalleryById(Id);
    }
    //find all student - get all
}
