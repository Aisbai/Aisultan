package model;

public class Route {

    private String from;
    private String to;
    private String time;

    public Route(String from, String to, String time) {
        this.from = from;
        this.to = to;
        this.time = time;
    }

    public String getTo() {
        return to;
    }

    @Override
    public String toString() {
        return from + " -> " + to + " (" + time + ")";
    }
}
