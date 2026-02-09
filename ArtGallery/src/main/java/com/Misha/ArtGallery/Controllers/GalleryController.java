package com.Misha.ArtGallery.Controllers;

import com.Misha.ArtGallery.Entity.Artwork;
import com.Misha.ArtGallery.Entity.Gallery;
import com.Misha.ArtGallery.Exceptions.NotFoundException;
import com.Misha.ArtGallery.Service.GalleryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/gallery")
public class GalleryController {

    private final GalleryService galleryService;
    @Autowired
    public GalleryController(GalleryService galleryService){
        this.galleryService = galleryService;
    }


    @GetMapping("/{gallery_id}")
    public ResponseEntity<?> getGalleryById(@PathVariable int gallery_id){
        try{
            Gallery gallery = this.galleryService.getGalleryById(gallery_id);
            return new ResponseEntity<>(gallery, HttpStatus.OK);
        } catch (NotFoundException e){
            return new ResponseEntity<>(Map.of("message", e.getMessage()), HttpStatus.NOT_FOUND);
        } catch (Exception e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }

    }

    @PostMapping("/add")
    public ResponseEntity<?> addGallery(@RequestBody Gallery gallery){
        try{
            return ResponseEntity.ok(this.galleryService.addGallery(gallery));
        } catch (Exception e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }

    }

    @PatchMapping("/update/{gallery_id}")
    public ResponseEntity<?> updateGallery(@PathVariable long gallery_id, @RequestBody @Validated Gallery gallery){
        try{
            if(gallery_id != gallery.getId()){
                return ResponseEntity.badRequest().body(Map.of("message", "The Id in the path and body are different"));
            }
            Gallery updatedGallery = this.galleryService.updateGallery(gallery_id, gallery);
            return ResponseEntity.ok(updatedGallery);
        } catch(NotFoundException e){
            return new ResponseEntity<>(Map.of("message", e.getMessage()), HttpStatus.NOT_FOUND);
        } catch (Exception e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllArtwork(){
        try{
            return ResponseEntity.ok(this.galleryService.getAllGallery());
        } catch (Exception e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }

    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteGalleryById(@PathVariable int Id){
        try{
            this.galleryService.deleteGalleryById(Id);
            return ResponseEntity.ok().build();
        } catch(Exception e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }

    }
}
