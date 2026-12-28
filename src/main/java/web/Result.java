package web;

import java.io.Serializable;

/** Bean with one check result; JSP reads it through the getters: ${result.x} */
public class Result implements Serializable {

    private final String x;
    private final String y;
    private final String r;
    private final boolean hit;
    private final long timestamp;
    private final long executionTime;

    public Result(String x, String y, String r, boolean hit, long timestamp, long executionTime) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.hit = hit;
        this.timestamp = timestamp;
        this.executionTime = executionTime;
    }

    public String getX() { return x; }
    public String getY() { return y; }
    public String getR() { return r; }
    public boolean isHit() { return hit; }
    public long getTimestamp() { return timestamp; }
    public long getExecutionTime() { return executionTime; }
}
