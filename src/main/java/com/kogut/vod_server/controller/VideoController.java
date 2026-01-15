package com.kogut.vod_server.controller;
import com.kogut.vod_server.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.kogut.vod_server.IdTag;
import com.kogut.vod_shared.Video;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@IdTag("251121000657690")
public class VideoController {


    @Autowired
    @IdTag("251121011919487")
    private final VideoService videoService;

    @IdTag("251121011706715")
    public VideoController(VideoService videoService) {
        this.videoService = videoService;
    }

    @GetMapping(value="/videos")
    @IdTag("251121010853543")
    public List<Video> getVideos() {
        return videoService.getAllVideos();
    }

    @GetMapping(value="/videos/{id}")
    @IdTag("251121013132542")
    public Video getVideoDetails(@PathVariable("id") String id) {
        Video video = videoService.findVideoById(id);
        if (video == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return video;
    }

    @GetMapping(value="/videos/stream/{id}")
    @IdTag("251121014051998")
    public ResponseEntity<Resource> streamVideo(@PathVariable("id") String id) {

        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_TYPE, "video/mp4");
        String file = "video" + id + ".mp4";
        Resource video = new ClassPathResource("static/videos/" + file);

        if (!video.exists()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(video, headers, HttpStatus.OK);

    }
}