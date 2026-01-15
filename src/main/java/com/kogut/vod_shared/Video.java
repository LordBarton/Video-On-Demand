package com.kogut.vod_shared;
import com.kogut.vod_server.IdTag;

import java.util.ArrayList;
import java.util.List;

@IdTag("251120204119861")
public class Video {

    @IdTag("251120205218106")
    private String id;

    @IdTag("251120205238313")
    private String title;

    @IdTag("251120205257839")
    private String description;

    @IdTag("251120205306783")
    private String length;

    @IdTag("251222171928473")
    private String filePath;

    @IdTag("260108175324215")
    private String posterPath;

    @IdTag("260112222746399")
    private List<String> tags = new ArrayList<>();

    @IdTag("251120224125568")
    public Video(String id, String title, String description, String length, String filePath, String posterPath, List<String> tags) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.length = length;
        this.filePath = filePath;
        this.posterPath = posterPath;
        this.tags = tags;
    }

    @IdTag("251210212813433")
    public Video() {

    }

    @IdTag("251120232142782")
    public String getId() {
        return id;
    }

    @IdTag("251120233316361")
    public String getTitle() {
        return title;
    }

    @IdTag("260112022347963")
    public void setTitle(String title) {
        this.title = title;
    }

    @IdTag("251120233444643")
    public String getDescription() {
        return description;
    }

    @IdTag("260112022423611")
    public void setDescription(String description) {
        this.description = description;
    }

    @IdTag("251120233505878")
    public String getLength() {
        return length;
    }

    @IdTag("260112022512344")
    public void setLength(String length) {
        this.length = length;
    }

    @IdTag("251222172512826")
    public String getFilePath() {
        return filePath;
    }

    @IdTag("260112022528879")
    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    @IdTag("260108175555880")
    public String getPosterPath() {
        return posterPath;
    }

    @IdTag("260112030051397")
    public void setPosterPath(String posterPath) {
        this.posterPath = posterPath;
    }

    @IdTag("260112222850130")
    public List<String> getTags() {
        return tags;
    }

    @IdTag("260112222911454")
    public void setTags(List<String> tags) {
        this.tags = tags;
    }
}