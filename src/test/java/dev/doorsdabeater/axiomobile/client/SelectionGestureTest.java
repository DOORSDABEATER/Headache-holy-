package dev.doorsdabeater.axiomobile.client;

import java.util.List;

/** Standalone regression checks; run with Java assertions enabled. */
public final class SelectionGestureTest {
    public static void main(String[] args) {
        var g = new SelectionGesture();
        g.begin(SelectionGesture.Kind.RECTANGLE, 10, 10);
        g.move(0, 0);
        var rect = g.finish(0, 0);
        assert SelectionGesture.contains(SelectionGesture.Kind.RECTANGLE, rect, 5, 5);
        assert !SelectionGesture.contains(SelectionGesture.Kind.RECTANGLE, rect, 11, 5);
        var triangle = List.of(new SelectionGesture.Sample(0,0),
            new SelectionGesture.Sample(10,0), new SelectionGesture.Sample(0,10));
        assert SelectionGesture.contains(SelectionGesture.Kind.LASSO, triangle, 2, 2);
        assert !SelectionGesture.contains(SelectionGesture.Kind.LASSO, triangle, 9, 9);
        g.begin(SelectionGesture.Kind.FREEHAND, 0, 0);
        g.cancel();
        assert !g.active();
        assert g.finish(1, 1).isEmpty();
        var b = new SelectionBounds();
        b.setSecond(new SelectionBounds.Point(1,2,3));
        assert b.bounds() == null;
        b.setFirst(new SelectionBounds.Point(0,0,0));
        b.setSecond(new SelectionBounds.Point(1,2,3));
        assert b.bounds().volume() == 24;
    }
}
