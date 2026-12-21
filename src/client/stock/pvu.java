// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.dnd.DragGestureEvent;
import java.awt.dnd.DragGestureListener;
import java.awt.dnd.DragSourceListener;

public class pvu
implements DragGestureListener {
    private nhv ajf = nhv.sgx();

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
                    nhv.aav(0, this.getClass().getName(), "SFDragGestureListener: DragList or Transferable is null!");
                }
                dragGestureEvent.startDrag(null, pwt2, dragSourceListener);
            }
            catch (Exception exception) {
                nhv.aav(0, this.getClass().getName(), "SFDragGestureListener: Exception! " + String.valueOf(exception));
            }
        } else if (component instanceof pvw) {
            pvw pvw2 = (pvw)((Object)component);
            try {
                cgf cgf2 = pvw2.toz();
                pwp pwp2 = new pwp(cgf2);
                DragSourceListener dragSourceListener = pvw2.toy();
                if (dragSourceListener == null) {
                    nhv.aav(0, this.getClass().getName(), "SFDragGestureListener: DragList or Transferable is null!");
                }
                dragGestureEvent.startDrag(null, pwp2, dragSourceListener);
            }
            catch (Exception exception) {
                nhv.aav(0, this.getClass().getName(), "SFDragGestureListener: Exception! " + String.valueOf(exception));
            }
        } else if (component instanceof pvx) {
            pvx pvx2 = (pvx)((Object)component);
            try {
                dxg dxg2 = pvx2.tpb();
                pws pws2 = new pws(dxg2);
                DragSourceListener dragSourceListener = pvx2.toy();
                if (dragSourceListener == null) {
                    nhv.aav(0, this.getClass().getName(), "SFDragGestureListener: DragList or Transferable is null!");
                }
                dragGestureEvent.startDrag(null, pws2, dragSourceListener);
            }
            catch (Exception exception) {
                nhv.aav(0, this.getClass().getName(), "SFDragGestureListener: Exception! " + String.valueOf(exception));
            }
        } else {
            nhv.brk("SFDragGestureListener: Error: Source does not implement SFObjectDragSource!");
        }
    }
}

