// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.dnd.DragGestureEvent;
import java.awt.dnd.DragGestureListener;
import java.awt.dnd.DragSourceListener;

public class cmw
implements DragGestureListener {
    private dkh Ua = dkh.aqz();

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
                    dkh.c(0, this.getClass().getName(), "SFDragGestureListener: DragList or Transferable is null!");
                }
                dragGestureEvent.startDrag(null, lkg2, dragSourceListener);
            }
            catch (Exception exception) {
                dkh.c(0, this.getClass().getName(), "SFDragGestureListener: Exception! " + exception);
            }
        } else if (component instanceof elw) {
            elw elw2 = (elw)((Object)component);
            try {
                esw esw2 = elw2.aEt();
                asl asl2 = new asl(esw2);
                DragSourceListener dragSourceListener = elw2.Vw();
                if (dragSourceListener == null) {
                    dkh.c(0, this.getClass().getName(), "SFDragGestureListener: DragList or Transferable is null!");
                }
                dragGestureEvent.startDrag(null, asl2, dragSourceListener);
            }
            catch (Exception exception) {
                dkh.c(0, this.getClass().getName(), "SFDragGestureListener: Exception! " + exception);
            }
        } else if (component instanceof lnc) {
            lnc lnc2 = (lnc)((Object)component);
            try {
                guv guv2 = lnc2.UO();
                bjc bjc2 = new bjc(guv2);
                DragSourceListener dragSourceListener = lnc2.Vw();
                if (dragSourceListener == null) {
                    dkh.c(0, this.getClass().getName(), "SFDragGestureListener: DragList or Transferable is null!");
                }
                dragGestureEvent.startDrag(null, bjc2, dragSourceListener);
            }
            catch (Exception exception) {
                dkh.c(0, this.getClass().getName(), "SFDragGestureListener: Exception! " + exception);
            }
        } else {
            dkh.print("SFDragGestureListener: Error: Source does not implement SFObjectDragSource!");
        }
    }
}

