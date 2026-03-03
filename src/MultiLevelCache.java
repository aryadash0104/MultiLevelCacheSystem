import java.util.*;

public class MultiLevelCache {

    private final int L1_MAX = 10;
    private final int L2_MAX = 50;

    private LinkedHashMap<String, Video> L1;
    private LinkedHashMap<String, Video> L2;
    private Map<String, Video> L3Database;

    private int l1Hits = 0;
    private int l2Hits = 0;
    private int l3Hits = 0;

    public MultiLevelCache() {

        L1 = new LinkedHashMap<>(16, 0.75f, true) {
            protected boolean removeEldestEntry(
                    Map.Entry<String, Video> eldest) {
                return size() > L1_MAX;
            }
        };

        L2 = new LinkedHashMap<>(16, 0.75f, true) {
            protected boolean removeEldestEntry(
                    Map.Entry<String, Video> eldest) {
                return size() > L2_MAX;
            }
        };

        L3Database = new HashMap<>();

        // Simulate database videos
        for (int i = 1; i <= 100; i++) {
            L3Database.put("video_" + i,
                    new Video("video_" + i,
                            "Video Content " + i));
        }
    }

    public Video getVideo(String videoId) {

        // L1 Check
        if (L1.containsKey(videoId)) {
            l1Hits++;
            System.out.println("L1 Cache HIT");
            return L1.get(videoId);
        }

        // L2 Check
        if (L2.containsKey(videoId)) {
            l2Hits++;
            System.out.println("L2 Cache HIT");

            Video video = L2.get(videoId);
            L1.put(videoId, video); // Promote to L1

            return video;
        }

        // L3 Database
        if (L3Database.containsKey(videoId)) {
            l3Hits++;
            System.out.println("L3 Database HIT");

            Video video = L3Database.get(videoId);

            L2.put(videoId, video); // Add to L2

            return video;
        }

        System.out.println("Video not found.");
        return null;
    }

    public void printStatistics() {

        int total = l1Hits + l2Hits + l3Hits;

        System.out.println("\n--- Cache Statistics ---");

        if (total == 0) {
            System.out.println("No requests made.");
            return;
        }

        System.out.println("L1 Hits: " + l1Hits);
        System.out.println("L2 Hits: " + l2Hits);
        System.out.println("L3 Hits: " + l3Hits);

        double hitRate =
                ((l1Hits + l2Hits) * 100.0) / total;

        System.out.println("Overall Cache Hit Rate: "
                + String.format("%.2f", hitRate) + "%");
    }
}