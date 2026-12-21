package dev.doorsdabeater.axiomobile.client;

import java.util.ArrayList;
import java.util.List;

/** Screen-space gesture capture; coordinates are in scaled GUI pixels. */
public final class SelectionGesture {
    public record Sample(double x, double y) {}
    public enum Kind { RECTANGLE, LASSO, FREEHAND }
    private Kind kind;
    private final ArrayList<Sample> points = new ArrayList<>();
    private boolean active;
    public void begin(Kind kind, double x, double y) {
        this.kind = java.util.Objects.requireNonNull(kind);
        points.clear();
        active = true;
        points.add(new Sample(x, y));
    }
    public void move(double x, double y) {
        if (!active || !Double.isFinite(x) || !Double.isFinite(y)) return;
        Sample last = points.get(points.size()-1);
        if (kind == Kind.RECTANGLE) {
            if (points.size() == 1) points.add(new Sample(x,y));
            else points.set(1,new Sample(x,y));
        } else if (Math.hypot(x-last.x(),y-last.y()) >= 2 && points.size() < 4096) {
            points.add(new Sample(x,y));
        }
    }
    public List<Sample> finish(double x, double y) {
        if (!active) return List.of();
        move(x,y);
        active = false;
        return List.copyOf(points);
    }
    public void cancel() { active = false; points.clear(); }
    public boolean active() { return active; }
    public List<Sample> preview() { return List.copyOf(points); }
    /** Even-odd polygon test; rectangle uses its two opposite corners. */
    public static boolean contains(Kind kind, List<Sample> p, double x, double y) {
        if (kind == Kind.RECTANGLE) {
            if (p.size()<2) return false;
            return x>=Math.min(p.get(0).x(),p.get(1).x()) && x<=Math.max(p.get(0).x(),p.get(1).x())
                && y>=Math.min(p.get(0).y(),p.get(1).y()) && y<=Math.max(p.get(0).y(),p.get(1).y());
        }
        if (p.size()<3) return false;
        boolean inside=false;
        for (int i=0,j=p.size()-1;i<p.size();j=i++) {
            Sample a=p.get(i), b=p.get(j);
            if ((a.y()>y)!=(b.y()>y) && x<(b.x()-a.x())*(y-a.y())/(b.y()-a.y())+a.x()) inside=!inside;
        }
        return inside;
    }
}
