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

class pwf
implements DragGestureListener,
DragSourceListener {
    private boolean cbqv;

    pwf() {
    }

    @Override
    public void dragGestureRecognized(DragGestureEvent dragGestureEvent) {
        Component component = dragGestureEvent.getComponent();
        if (component instanceof pvy) {
            pvy pvy2 = (pvy)((Object)component);
            try {
                duz duz2 = pvy2.tpa();
                pwt pwt2 = new pwt(duz2);
                DragSourceListener dragSourceListener = pvy2.toy();
                if (dragSourceListener == null) {
                    System.out.println("SFDragGestureListener: DragList or Transferable is null!");
                }
                dragGestureEvent.startDrag(null, pwt2, dragSourceListener);
                return;
            }
            catch (Exception exception) {
                System.out.println("SFDragGestureListener: Exception! " + String.valueOf(exception));
            }
        } else if (component instanceof pvw) {
            pvw pvw2 = (pvw)((Object)component);
            try {
                cgf cgf2 = pvw2.toz();
                pwp pwp2 = new pwp(cgf2);
                DragSourceListener dragSourceListener = pvw2.toy();
                if (dragSourceListener == null) {
                    System.out.println("SFDragGestureListener: DragList or Transferable is null!");
                }
                dragGestureEvent.startDrag(null, pwp2, dragSourceListener);
                return;
            }
            catch (Exception exception) {
                System.out.println("SFDragGestureListener: Exception! " + String.valueOf(exception));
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
}

