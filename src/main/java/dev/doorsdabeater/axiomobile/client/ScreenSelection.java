package dev.doorsdabeater.axiomobile.client;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/** Converts a screen-space selection into a bounded set of world block positions.
 * The caller supplies projection and visibility for its current camera frame.
 */
public final class ScreenSelection {
    public record Projected(double x, double y, boolean visible) {}
    private ScreenSelection() {}

    public static List<SelectionBounds.Point> select(SelectionGesture.Kind kind,
            List<SelectionGesture.Sample> outline,
            Iterable<SelectionBounds.Point> candidates,
            Function<SelectionBounds.Point, Projected> project, int limit) {
        if (limit < 0) throw new IllegalArgumentException("Negative limit");
        if (limit == 0 || outline.size() < (kind == SelectionGesture.Kind.RECTANGLE ? 2 : 3))
            return List.of();
        var result = new ArrayList<SelectionBounds.Point>();
        for (var point : candidates) {
            var p = project.apply(point);
            if (p == null || !p.visible() || !Double.isFinite(p.x()) || !Double.isFinite(p.y())) continue;
            if (SelectionGesture.contains(kind, outline, p.x(), p.y())) {
                result.add(point);
                if (result.size() == limit) break;
            }
        }
        return List.copyOf(result);
    }
}
