// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.dnd.DragGestureListener;
import java.awt.dnd.DragGestureRecognizer;
import java.awt.dnd.DragSource;
import java.awt.event.MouseEvent;
import javax.swing.JComponent;

class pwg
extends DragGestureRecognizer {
    pwg(DragGestureListener dragGestureListener) {
        super(DragSource.getDefaultDragSource(), null, 0, dragGestureListener);
    }

    void aaa(JComponent jComponent, MouseEvent mouseEvent, int n, int n2) {
        this.setComponent(jComponent);
        this.setSourceActions(n);
        this.appendEvent(mouseEvent);
        this.fireDragGestureRecognized(n2, mouseEvent.getPoint());
    }

    @Override
    protected void registerListeners() {
    }

    @Override
    protected void unregisterListeners() {
    }
}

