package com.example.lastfmofirhomework.DTOS;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class SongInfo {
    private String name;
    private String url;
    private int playcount;
}
