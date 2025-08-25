package com.example.lastfmofirhomework.Controller;

import com.example.lastfmofirhomework.Service.MusicService;
import com.example.lastfmofirhomework.DTOS.SongInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/music")
public class MusicController {

    @Autowired
    private MusicService musicService;
    //לשימוש בPostMan
    //http://localhost:8080/api/music/raw?artistName=Warning
    @GetMapping("/raw")
    public String getTopSongsRaw(@RequestParam String artistName) {
        return musicService.getTopSongsRaw(artistName);
    }
    //לשימוש בPostMan
    //http://localhost:8080/api/music/parsed?artistName=Warning
    @GetMapping("/parsed")
    public List<SongInfo> getTopSongsParsed(@RequestParam String artistName) throws Exception {
        return musicService.getTopSongsParsed(artistName);
    }
}
