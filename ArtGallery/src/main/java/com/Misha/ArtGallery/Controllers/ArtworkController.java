package com.Misha.ArtGallery.Controllers;

import com.Misha.ArtGallery.Service.ArtistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.Misha.ArtGallery.Entity.Artwork;
import com.Misha.ArtGallery.Service.ArtworkService;
import org.springframework.boot.json.JsonParseException;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/artwork")
public class ArtworkController {

    private final ArtworkService artwrokService;
    @Autowired
    public ArtworkController(ArtworkService artworkService){
        this.artwrokService = artworkService;
    }

    @GetMapping("/get_artwork")
    public Artwork getArtworkbyId(@RequestParam int Id){
        return this.artwrokService.getArtworkById(Id);
    }

    @PostMapping("/add_artwork")
    public Artwork addArtwork(@RequestBody Artwork artwork){
        return this.artwrokService.addArtwork(artwork);
    }

    @DeleteMapping("/delete_artwork")
    public void deleteArtworkById(@PathVariable int Id){
        this.artwrokService.deleteArtworkById(Id);
    }


}
