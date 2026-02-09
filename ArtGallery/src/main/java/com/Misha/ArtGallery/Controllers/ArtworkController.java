package com.Misha.ArtGallery.Controllers;

import com.Misha.ArtGallery.Entity.Artist;
import com.Misha.ArtGallery.Exceptions.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.Misha.ArtGallery.Entity.Artwork;
import com.Misha.ArtGallery.Service.ArtworkService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/artwork")
public class ArtworkController {

    private final ArtworkService artworkService;
    @Autowired
    public ArtworkController(ArtworkService artworkService){
        this.artworkService = artworkService;
    }

    @GetMapping("/{artwork_id}")
    public ResponseEntity<?> getArtworkbyId(@RequestParam long artwork_id){
        try{
            Artwork artwork = this.artworkService.getArtworkById(artwork_id);
            return new ResponseEntity<>(artwork, HttpStatus.OK);
        } catch(NotFoundException e){
            return new ResponseEntity<>(Map.of("message",e.getMessage()), HttpStatus.NOT_FOUND);
        } catch(Exception e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }

    }

    @PostMapping("/add/artwork")
    public ResponseEntity<?> addArtwork(@RequestBody Artwork artwork){
        try{
            return ResponseEntity.ok(this.artworkService.addArtwork(artwork));
        } catch (Exception e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PutMapping("/update/artwork/{artwork_id}")
    public ResponseEntity<?> updateArtwork(@PathVariable long artwork_id, @RequestBody Artwork artwork){
        try{
            if(artwork_id != artwork.getId()){
                return ResponseEntity.badRequest().body(Map.of("message", "The Id in the path and body are different"));
            }
            Artwork updatedArtwork = this.artworkService.updateArtwork(artwork_id, artwork);
            return ResponseEntity.ok(updatedArtwork);
        } catch (NotFoundException e){
            return new ResponseEntity<>(Map.of("message", e.getMessage()), HttpStatus.NOT_FOUND);
        } catch (Exception e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @GetMapping("get/all")
    public ResponseEntity<?> getAllArtwork(){
        try{
            return ResponseEntity.ok(this.artworkService.getAllArtwork());
        } catch (Exception e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @DeleteMapping("/delete/artwork/{artwork_id}")
    public ResponseEntity<?> deleteArtworkById(@PathVariable long artwork_id){
        try{
            this.artworkService.deleteArtworkById(artwork_id);
            return ResponseEntity.ok().build();
        } catch(Exception e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }

    }


}
