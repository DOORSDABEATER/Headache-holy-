package dev.doorsdabeater.axiomobile.client;

/** Inclusive block-coordinate selection, independent of the rendering backend. */
public final class SelectionBounds {
    public record Point(int x, int y, int z) {}
    public record Bounds(Point min, Point max) {
        public long volume() {
            long x = (long) max.x() - min.x() + 1;
            long y = (long) max.y() - min.y() + 1;
            long z = (long) max.z() - min.z() + 1;
            try { return Math.multiplyExact(Math.multiplyExact(x, y), z); }
            catch (ArithmeticException e) { return Long.MAX_VALUE; }
        }
    }
    private Point first;
    private Point second;
    public void setFirst(Point point) { first = point; second = null; }
    public void setSecond(Point point) {
        if (first == null) first = point;
        else second = point;
    }
    public Point first() { return first; }
    public Point second() { return second; }
    public void clear() { first = null; second = null; }
    public Bounds bounds() {
        if (first == null || second == null) return null;
        return new Bounds(new Point(Math.min(first.x(), second.x()), Math.min(first.y(), second.y()), Math.min(first.z(), second.z())),
            new Point(Math.max(first.x(), second.x()), Math.max(first.y(), second.y()), Math.max(first.z(), second.z())));
    }
}
