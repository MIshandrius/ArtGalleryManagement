package com.Misha.ArtGallery.Controllers;


import com.Misha.ArtGallery.Exceptions.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.Misha.ArtGallery.Entity.Artist;
import com.Misha.ArtGallery.Service.ArtistService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/artist")
public class ArtistController {

    private  final ArtistService artistService;

    @Autowired
    public ArtistController(ArtistService artistService){
        this.artistService = artistService;
    }

    @GetMapping("/{artist_id}")
    public ResponseEntity<?> getArtistById(@PathVariable long artist_id){
        try{
            Artist artist = this.artistService.getArtistById(artist_id);
            return new ResponseEntity<>(artist, HttpStatus.OK);
        } catch (NotFoundException e){
            return new ResponseEntity<>(Map.of("message", e.getMessage()), HttpStatus.NOT_FOUND);
        } catch (Exception e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PostMapping("/add")
    public ResponseEntity<?> addArtist(@RequestBody Artist artist){
        try{
            return ResponseEntity.ok(this.artistService.addArtist(artist));
        } catch (Exception e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PutMapping("/update/{artist_id}")
    public ResponseEntity<?> updateArtist(@PathVariable long artist_id, @RequestBody @Validated Artist artist){
        try{
            if(artist_id != artist.getId()){
                return ResponseEntity.badRequest().body(Map.of("message", "The Id in the path and body are different"));
            }
            Artist updatedArtist = this.artistService.updateArtist(artist_id, artist);
            return ResponseEntity.ok(updatedArtist);
        } catch(NotFoundException e){
            return new ResponseEntity<>(Map.of("message", e.getMessage()), HttpStatus.NOT_FOUND);
        } catch (Exception e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @GetMapping("get/all")
    public ResponseEntity<?> getAllArist(){
        try{
            return ResponseEntity.ok(this.artistService.getAllArtist());
        } catch (Exception e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @DeleteMapping("/delete/{artist_id}")
    public ResponseEntity<?> deleteArtistById(@PathVariable long artist_id){
        try{
            this.artistService.deleteArtistById(artist_id);
            return ResponseEntity.ok().build();
        } catch(Exception e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }
}
