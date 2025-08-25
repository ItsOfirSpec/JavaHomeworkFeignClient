package com.example.lastfmofirhomework.Service;

import com.example.lastfmofirhomework.Client.MusicApiClient;
import com.example.lastfmofirhomework.DTOS.SongInfo;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MusicService {

    @Autowired
    private MusicApiClient musicApiClient;

    private final ObjectMapper objectMapper = new ObjectMapper();

    private final String API_KEY = "b29e438c9f908615d266ec7e5bea0ad2";

    public String getTopSongsRaw(String artistName) {
        return musicApiClient.fetchTopTracksRaw("artist.gettoptracks", artistName, API_KEY, "json");
    }

    public List<SongInfo> getTopSongsParsed(String artistName) throws Exception {
        String json = getTopSongsRaw(artistName);

        JsonNode root = objectMapper.readTree(json);
        JsonNode trackNodes = root.path("toptracks").path("track");

        return objectMapper.readerForListOf(SongInfo.class).readValue(trackNodes);
    }
}

