// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.dnd.DragGestureRecognizer;
import java.awt.dnd.DragSource;
import java.awt.event.MouseEvent;

final class hyg
extends DragGestureRecognizer {
    public hyg(Component component, int n, MouseEvent mouseEvent) {
        super(new DragSource(), component, n);
        this.appendEvent(mouseEvent);
    }

    @Override
    protected void registerListeners() {
    }

    @Override
    protected void unregisterListeners() {
    }
}

