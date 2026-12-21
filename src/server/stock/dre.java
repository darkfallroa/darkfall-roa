// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.dnd.DragGestureEvent;
import java.awt.dnd.DragGestureListener;
import java.awt.dnd.DragSourceContext;
import java.awt.dnd.DragSourceDragEvent;
import java.awt.dnd.DragSourceDropEvent;
import java.awt.dnd.DragSourceEvent;
import java.awt.dnd.DragSourceListener;
import javax.swing.JComponent;

class dre
implements DragGestureListener,
DragSourceListener {
    private boolean eAW;

    private dre() {
    }

    @Override
    public void dragGestureRecognized(DragGestureEvent dragGestureEvent) {
        Component component = dragGestureEvent.getComponent();
        if (component instanceof bre) {
            bre bre2 = (bre)((Object)component);
            try {
                lzg lzg2 = bre2.Vv();
                lkg lkg2 = new lkg(lzg2);
                DragSourceListener dragSourceListener = bre2.Vw();
                if (dragSourceListener == null) {
                    System.out.println("SFDragGestureListener: DragList or Transferable is null!");
                }
                dragGestureEvent.startDrag(null, lkg2, dragSourceListener);
                return;
            }
            catch (Exception exception) {
                System.out.println("SFDragGestureListener: Exception! " + exception);
            }
        } else if (component instanceof elw) {
            elw elw2 = (elw)((Object)component);
            try {
                esw esw2 = elw2.aEt();
                asl asl2 = new asl(esw2);
                DragSourceListener dragSourceListener = elw2.Vw();
                if (dragSourceListener == null) {
                    System.out.println("SFDragGestureListener: DragList or Transferable is null!");
                }
                dragGestureEvent.startDrag(null, asl2, dragSourceListener);
                return;
            }
            catch (Exception exception) {
                System.out.println("SFDragGestureListener: Exception! " + exception);
            }
        } else {
            System.out.println("SFDragGestureListener: Error: Source does not implement SFObjectDragSource!");
        }
    }

    @Override
    public void dragEnter(DragSourceDragEvent dragSourceDragEvent) {
    }

    @Override
    public void dragOver(DragSourceDragEvent dragSourceDragEvent) {
    }

    @Override
    public void dragExit(DragSourceEvent dragSourceEvent) {
    }

    @Override
    public void dragDropEnd(DragSourceDropEvent dragSourceDropEvent) {
        DragSourceContext dragSourceContext = dragSourceDropEvent.getDragSourceContext();
        JComponent jComponent = (JComponent)dragSourceContext.getComponent();
    }

    @Override
    public void dropActionChanged(DragSourceDragEvent dragSourceDragEvent) {
    }

    /* synthetic */ dre(eus eus2) {
        this();
    }
}

