import java.util.*;

public class GP {
    private final String name;
    private final Map<Driver, Time> times = new HashMap<>();

    public GP(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    void recordTime(Driver driver, Time time) {
        times.put(driver, time);
        driver.addRacedGP(this);
    }

    public List<Driver> getGPRanking() {
        List<Driver> ranking = new ArrayList<>(times.keySet());
        ranking.sort(Comparator.comparing(times::get));
        return ranking;
    }

    public int getPosition(Driver driver) {
        List<Driver> ranking = getGPRanking();
        int index = ranking.indexOf(driver);
        return index >= 0 ? index + 1 : -1;
    }
}