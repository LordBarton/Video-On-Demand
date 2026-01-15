package com.kogut.vod_server.service;
import com.kogut.vod_server.IdTag;
import org.springframework.stereotype.Service;
import com.kogut.vod_shared.Video;
import java.util.List;
import java.util.ArrayList;

@Service
@IdTag("251120211121162")
public class VideoService {

    @IdTag("251120212938173")
    private List<Video> videos = new ArrayList<>();

    @IdTag("251120223235360")
    public VideoService() {
        videos.add(new Video("1", "Squirrel 1",
                "A heartwarming close-up encounter with a tiny forest resident as a friendly squirrel is hand-fed an assortment of nuts in a tranquil park setting.",
                "00:00:15",  "video1.mp4", "poster1.jpg",
                List.of("Nature", "Animal", "Wildlife", "Cute", "Forest")));

        videos.add(new Video("2", "Fish",
                "Explore the serene depths of a vibrant coral reef as a colorful tropical fish glides gracefully through crystal-clear turquoise water.",
                "00:00:05", "video2.mp4", "poster2.jpg",
                List.of("Nature", "Animal", "Underwater", "Ocean", "Tropical")));

        videos.add(new Video("3", "SwordFight",
                "An epic medieval clash filled with the clanging of steel and gritty determination; for these battle-hardened knights, this brutal duel is just another day at the office.",
                "00:00:48", "video3.mp4", "poster3.jpg",
                List.of("Action", "Knights", "Medieval", "Combat", "Historical")));

        videos.add(new Video("4", "Drift",
                "High-octane excitement on the asphalt as a high-performance sports car pushes its limits, drifting through tight corners amidst a cloud of burning rubber.",
                "00:00:17", "video4.mp4", "poster4.jpg",
                List.of("Cars", "Racing", "Action", "Speed", "Automotive")));

        videos.add(new Video("5", "Eagle",
                "Witness the breathtaking sight of a bald eagle soaring majestically through the endless blue sky, embodying the pure essence of freedom and power.",
                "00:00:09", "video5.mp4", "poster5.jpg",
                List.of("Nature", "Birds", "Animal", "Sky", "Majestic")));

        videos.add(new Video("6", "Fireworks",
                "A spectacular and vibrant pyrotechnic display lighting up the night sky over the Dubai skyline in a dazzling celebration of the New Year.",
                "00:00:37", "video6.mp4", "poster6.jpg",
                List.of("Show", "Action", "Fireworks", "Dubai", "Event")));

        videos.add(new Video("7", "Midnight Waltz",
                "A sweeping 19th-century period drama following a doomed romance; a heartbreaking tale of forbidden love that culminates in a tragic end for the star-crossed lovers.",
                "00:00:36", "video7.mp4", "poster7.jpg",
                List.of("Drama", "Romance", "Historical", "Tragedy", "Period Piece")));
    }

    @IdTag("251120225945911")
    public List<Video> getAllVideos() {
        return videos;
    }

    @IdTag("251120231709540")
    public Video findVideoById(String id) {
        for (Video video : videos) {
            if (video.getId().equals(id)) {
                return video;
            }
        }
        return null;
    }
}