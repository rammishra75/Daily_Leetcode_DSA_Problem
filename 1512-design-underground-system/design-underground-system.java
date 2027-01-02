import java.util.HashMap;
import java.util.Map;

class UndergroundSystem {
    private static class CheckIn {
        final String station;
        final int time;

        CheckIn(String station, int time) {
            this.station = station;
            this.time = time;
        }
    }

    private final Map<Integer, CheckIn> checkIns = new HashMap<>();
    // stats[0] = total travel time (long to avoid overflow), stats[1] = trip count
    private final Map<String, long[]> routeStats = new HashMap<>();

    public UndergroundSystem() {}

    public void checkIn(int id, String stationName, int t) {
        checkIns.put(id, new CheckIn(stationName, t));
    }

    public void checkOut(int id, String stationName, int t) {
        CheckIn start = checkIns.remove(id);
        if (start == null) {
            return;
        }

        String routeKey = start.station + "->" + stationName;
        long[] stats = routeStats.computeIfAbsent(routeKey, k -> new long[2]);
        stats[0] += (long) t - start.time;
        stats[1] += 1;
    }

    public double getAverageTime(String startStation, String endStation) {
        String routeKey = startStation + "->" + endStation;
        long[] stats = routeStats.get(routeKey);
        return (double) stats[0] / stats[1];
    }
}


/**
 * Your UndergroundSystem object will be instantiated and called as such:
 * UndergroundSystem obj = new UndergroundSystem();
 * obj.checkIn(id,stationName,t);
 * obj.checkOut(id,stationName,t);
 * double param_3 = obj.getAverageTime(startStation,endStation);
 */