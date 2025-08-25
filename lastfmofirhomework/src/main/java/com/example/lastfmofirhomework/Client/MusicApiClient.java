package com.example.lastfmofirhomework.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "musicApiClient", url = "http://ws.audioscrobbler.com/2.0/")
public interface MusicApiClient {

    @GetMapping
    String fetchTopTracksRaw(
            @RequestParam("method") String method,
            @RequestParam("artist") String artistName,
            @RequestParam("api_key") String apiKey,
            @RequestParam("format") String format
    );
}
