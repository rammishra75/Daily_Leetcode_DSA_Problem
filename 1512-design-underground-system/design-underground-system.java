import java.util.HashMap;
import java.util.Map;

class UndergroundSystem {

    private static class CheckInInfo {
        String stationName;
        int time;

        CheckInInfo(String stationName, int time) {
            this.stationName = stationName;
            this.time = time;
        }
    }

    private static class RouteStats {
        long totalTime;
        int count;

        RouteStats() {
            this.totalTime = 0;
            this.count = 0;
        }
    }

    private final Map<Integer, CheckInInfo> checkIns;
    private final Map<String, RouteStats> routeStats;

    public UndergroundSystem() {
        this.checkIns = new HashMap<>();
        this.routeStats = new HashMap<>();
    }

    public void checkIn(int id, String stationName, int t) {
        checkIns.put(id, new CheckInInfo(stationName, t));
    }

    public void checkOut(int id, String stationName, int t) {
        CheckInInfo info = checkIns.remove(id);
        String routeKey = info.stationName + "->" + stationName;
        
        RouteStats stats = routeStats.computeIfAbsent(routeKey, k -> new RouteStats());
        stats.totalTime += (t - info.time);
        stats.count++;
    }

    public double getAverageTime(String startStation, String endStation) {
        String routeKey = startStation + "->" + endStation;
        RouteStats stats = routeStats.get(routeKey);
        return (double) stats.totalTime / stats.count;
    }
}


/**
 * Your UndergroundSystem object will be instantiated and called as such:
 * UndergroundSystem obj = new UndergroundSystem();
 * obj.checkIn(id,stationName,t);
 * obj.checkOut(id,stationName,t);
 * double param_3 = obj.getAverageTime(startStation,endStation);
 */