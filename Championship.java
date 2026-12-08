import java.util.*;

public class Championship {
    private final Map<String, Driver> drivers = new HashMap<>();
    private final Map<String, GP> grandPrixMap = new HashMap<>();

    public Driver createDriver(String name) {
        Driver driver = new Driver(name);
        drivers.put(name, driver);
        return driver;
    }

    public Collection<Driver> getDrivers() {
        return Collections.unmodifiableCollection(drivers.values());
    }

    public Driver getDriver(String name) {
        return drivers.get(name);
    }

    public GP defineGrandPrix(String name) {
        GP gp = new GP(name);
        grandPrixMap.put(name, gp);
        return gp;
    }

    public GP getGrandPrix(String name) {
        return grandPrixMap.get(name);
    }

    public Time setTime(GP gp, Driver driver, int hours, int minutes, int seconds, int cents) {
        if (gp == null || driver == null) {
            return null;
        }
        Time time = new Time(hours, minutes, seconds, cents);
        gp.recordTime(driver, time);
        return time;
    }

    public Collection<Driver> getChampionshipRanking() {
        List<Driver> ranking = new ArrayList<>(drivers.values());
        ranking.sort(Comparator.comparingInt(Driver::getPoints).reversed());
        return ranking;
    }
}