public class Time implements Comparable<Time> {
    private final int hours;
    private final int minutes;
    private final int seconds;
    private final int cents;

    public Time(int hours, int minutes, int seconds, int cents) {
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;    
        this.cents = cents;
    }

    private long toTotalCents() {
        return (((long) hours * 60 + minutes) * 60 + seconds) * 100 + cents;
    }

    @Override
    public int compareTo(Time other) {
        return Long.compare(this.toTotalCents(), other.toTotalCents());
    }

    @Override
    public String toString() {
        return hours + ":" + minutes + ":" + seconds + "." + cents;
    }
}