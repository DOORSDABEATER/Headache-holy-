package dev.doorsdabeater.axiomobile.client;

public final class RayMath {
    private RayMath() {}
    public record Vec(double x, double y, double z) {
        public Vec add(Vec b) { return new Vec(x+b.x, y+b.y, z+b.z); }
        public Vec scale(double s) { return new Vec(x*s, y*s, z*s); }
        public Vec normalized() {
            double n = Math.sqrt(x*x+y*y+z*z);
            if (!(n > 0) || !Double.isFinite(n)) throw new IllegalArgumentException("Invalid vector");
            return scale(1/n);
        }
    }
    public record Ray(Vec origin, Vec direction) {
        public Ray { direction = direction.normalized(); }
        public Vec at(double distance) { return origin.add(direction.scale(distance)); }
    }
    public static Ray project(Vec eye, Vec forward, Vec right, Vec up,
                              double normalizedX, double normalizedY, double verticalFov, double aspect) {
        if (!(verticalFov > 0 && verticalFov < Math.PI && aspect > 0))
            throw new IllegalArgumentException("Invalid projection");
        double t = Math.tan(verticalFov / 2);
        return new Ray(eye, forward.add(right.scale(normalizedX*t*aspect)).add(up.scale(normalizedY*t)));
    }
}
