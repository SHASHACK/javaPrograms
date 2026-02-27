package Googs.top3;

import java.sql.Timestamp;
import java.util.*;

class LogRecord {
    String id;
    long time;

    LogRecord(String id, long time) {
        this.id = id;
        this.time = time;
    }
}

class VideoStats {
    String id;
    int count;
    long lastTimeViewed;

    VideoStats(String id) {
        this.id = id;
        this.count = 0;
        this.lastTimeViewed = Long.MAX_VALUE;
    }

    public String toString() {
        return this.id +" "+ this.count+" "+ this.lastTimeViewed;
    }


}

public class Top3 {

    private static List<VideoStats> getTop3(List<LogRecord> records) {
        Collections.sort(records, Comparator.comparingLong(a -> a.time));

        Map<String, VideoStats> track = new HashMap<>();
        Comparator<VideoStats> comp = (a,b) -> {
            if(a.count != b.count) return Integer.compare(b.count,a.count);
            if(a.lastTimeViewed != b.lastTimeViewed) return Long.compare(a.lastTimeViewed,b.lastTimeViewed);
            return a.id.compareTo(b.id);
        };
        TreeSet<VideoStats> occurances = new TreeSet<>(comp);


        for( LogRecord curr : records) {
            VideoStats vs = track.getOrDefault(curr.id,new VideoStats(curr.id));

            if(vs.count >0){
                occurances.remove(vs);
            }

            vs.count++;
            vs.lastTimeViewed = curr.time;

            track.put(curr.id, vs);
            occurances.add(vs);

        }
        System.out.println(occurances);

        List<VideoStats> res = new ArrayList<>();

        if (occurances.size() <3) {
            res.addAll(occurances);
            return res;
        }

        Iterator<VideoStats> it = occurances.iterator();

        for(int i =0;i<3;i++) {
            res.add(it.next());
        }
        return res;

    }

    private static List<VideoStats> getTop3_2(List<LogRecord> records) {
        ArrayList<VideoStats> res = new ArrayList<>();

        HashMap<String, VideoStats> trackVideoCounts = new HashMap<>();
        Collections.sort(records, Comparator.comparingLong(a -> a.time));

        Comparator<VideoStats> comp = getVideoStatsComparator();


        TreeSet<VideoStats> videoOrdering = new TreeSet<>(comp);


        for(LogRecord curr : records){

            VideoStats vid = trackVideoCounts.getOrDefault(curr.id, new VideoStats(curr.id));

            if(vid.count >0 ){
                videoOrdering.remove(vid);
            }

            vid.count++;
            vid.lastTimeViewed = curr.time;

            trackVideoCounts.put(curr.id,vid);
            videoOrdering.add(vid);


        }

        if (videoOrdering.size() <3) {
            res.addAll(videoOrdering);
            return res;
        }

        Iterator<VideoStats> it = videoOrdering.iterator();

        for(int i =0;i<3;i++) {
            res.add(it.next());
        }
        return res;

    }

    private static Comparator<VideoStats> getVideoStatsComparator() {
        Comparator<VideoStats> comp = (a,b) -> {
            if(a.count != b.count) return Integer.compare(b.count,a.count);
            if(a.lastTimeViewed != b.lastTimeViewed) return Long.compare(a.lastTimeViewed,b.lastTimeViewed);
            return a.id.compareTo(b.id);
        };
        return comp;
    }

    public static void main(String[] args) {
        List<LogRecord> logs = new ArrayList<>(List.of(

                new LogRecord("edge_video_alpha", 151),
                new LogRecord("edge_video_alpha", 152),
                new LogRecord("edge_video_alpha", 153), // count = 3, earlier
                new LogRecord("edge_video_alpha", 154),

                new LogRecord("edge_video_beta", 154),
                new LogRecord("edge_video_beta", 155),
                new LogRecord("edge_video_beta", 160),  // count = 3, later (should lose)
                new LogRecord("edge_video_beta", 161),
                new LogRecord("edge_video_beta", 162),


// Case 2: same count AND same timestamp → ID tie-break
                new LogRecord("edge_video_charlie", 200),
                new LogRecord("edge_video_charlie", 201),
                new LogRecord("edge_video_charlie", 300), // count = 3

                new LogRecord("edge_video_delta", 210),
                new LogRecord("edge_video_delta", 220),
                new LogRecord("edge_video_delta", 300),   // count = 3, same timestamp

// lexicographically: charlie < delta → charlie wins


// Case 3: 4th temporarily ties but later loses
                new LogRecord("edge_video_temp", 310),
                new LogRecord("edge_video_temp", 320),
                new LogRecord("edge_video_temp", 330), // temp = 3 (temporarily 3rd)

                new LogRecord("ai_explained", 340),    // ai_explained pulls ahead
                new LogRecord("ai_explained", 350),

// edge_video_temp should fall out


// Case 4: 3-way tie for 3rd place
                new LogRecord("edge_video_x", 400),
                new LogRecord("edge_video_x", 401),
                new LogRecord("edge_video_x", 402),

                new LogRecord("edge_video_y", 403),
                new LogRecord("edge_video_y", 404),
                new LogRecord("edge_video_y", 405),

                new LogRecord("edge_video_z", 406),
                new LogRecord("edge_video_z", 407),
                new LogRecord("edge_video_z", 408)
        ));
        List<VideoStats> res = getTop3_2(logs);
        System.out.print(res);
    }


}
