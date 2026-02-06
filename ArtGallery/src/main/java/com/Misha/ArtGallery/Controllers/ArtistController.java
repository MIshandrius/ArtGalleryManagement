package com.Misha.ArtGallery.Controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.Misha.ArtGallery.Entity.Artist;
import com.Misha.ArtGallery.Service.ArtistService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/artist")
public class ArtistController {

    private  final ArtistService artistService;

    @Autowired
    public ArtistController(ArtistService artistService){
        this.artistService = artistService;
    }
    @GetMapping("/student_id")
    public Artist getArtistById(@RequestParam long Id){
        return this.artistService.getArtistById(Id);

    }

    @PostMapping("/add_artist")
    public Artist addArtist(@RequestBody Artist artist){
        return this.artistService.addArtist(artist);

    }

    @PutMapping("/update_artist/{artist_id}")
    public Artist updateArtist(@PathVariable int artist_id, @RequestBody Artist artist){
        if(artist_id != artist.getId()){

        }
        return this.artistService.updateArtist(artist);
    }

    @DeleteMapping("/delete_artist_by_id")
    public void deleteArtistById(@RequestBody long Id){
        this.artistService.deleteArtistById(Id);
    }
    //find all student - get all
}
