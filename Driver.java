import java.util.*;

public class Driver {
    private static final int[] POINTS = {25, 18, 15, 12, 10, 8, 6, 4, 2, 1};

    private final String name;
    private final List<GP> racedGPs = new ArrayList<>();

    public Driver(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    void addRacedGP(GP gp) {
        if (gp != null && !racedGPs.contains(gp)) {
            racedGPs.add(gp);
        }
    }

    public List<GP> getRaced() {
        return Collections.unmodifiableList(racedGPs);
    }

    public int getPoints() {
        int total = 0;
        for (GP gp : racedGPs) {
            int pos = gp.getPosition(this);
            if (pos >= 1 && pos <= POINTS.length) {
                total += POINTS[pos - 1];
            }
        }
        return total;
    }
}