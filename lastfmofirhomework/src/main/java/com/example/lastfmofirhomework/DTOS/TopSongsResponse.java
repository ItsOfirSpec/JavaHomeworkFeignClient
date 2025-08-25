package com.example.lastfmofirhomework.DTOS;
import lombok.Data;
import java.util.List;

@Data
public class TopSongsResponse {
    private List<SongInfo> tracks;
}
