// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.dnd.DragGestureListener;
import java.awt.dnd.DragGestureRecognizer;
import java.awt.dnd.DragSource;
import java.awt.event.MouseEvent;
import javax.swing.JComponent;

class ajw
extends DragGestureRecognizer {
    ajw(DragGestureListener dragGestureListener) {
        super(DragSource.getDefaultDragSource(), null, 0, dragGestureListener);
    }

    void a(JComponent jComponent, MouseEvent mouseEvent, int n2, int n3) {
        this.setComponent(jComponent);
        this.setSourceActions(n2);
        this.appendEvent(mouseEvent);
        this.fireDragGestureRecognized(n3, mouseEvent.getPoint());
    }

    @Override
    protected void registerListeners() {
    }

    @Override
    protected void unregisterListeners() {
    }
}

