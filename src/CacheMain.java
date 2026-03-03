public class CacheMain {

    public static void main(String[] args) {

        MultiLevelCache cache =
                new MultiLevelCache();

        cache.getVideo("video_10");
        cache.getVideo("video_10"); // Should hit L1

        cache.getVideo("video_20");
        cache.getVideo("video_20"); // L1

        cache.getVideo("video_30");

        cache.printStatistics();
    }
}
