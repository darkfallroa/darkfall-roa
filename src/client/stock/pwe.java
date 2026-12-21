// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.Transferable;
import java.awt.dnd.DragSourceListener;
import java.awt.event.InputEvent;
import java.awt.event.MouseEvent;
import javax.swing.JComponent;

public class pwe
extends pwl {
    private static pwg cbqu = null;

    @Override
    public void exportAsDrag(JComponent jComponent, InputEvent inputEvent, int n) {
        int n2 = this.getSourceActions(jComponent);
        int n3 = n2 & n;
        if (!(inputEvent instanceof MouseEvent)) {
            n3 = 0;
        }
        if (n3 != 0) {
            if (cbqu == null) {
                cbqu = new pwg(new pwf());
            }
            cbqu.aaa(jComponent, (MouseEvent)inputEvent, n2, n3);
        } else {
            this.exportDone(jComponent, null, 0);
        }
    }

    @Override
    protected Transferable createTransferable(JComponent jComponent) {
        nhv.aav(5, "SFFileChooserTranseferable", "GOING FOR GOLD");
        pwo pwo2 = null;
        if (jComponent instanceof pvy) {
            pvy pvy2 = (pvy)((Object)jComponent);
            try {
                duz duz2 = pvy2.tpa();
                pwo2 = new pwt(duz2);
                DragSourceListener dragSourceListener = pvy2.toy();
                if (dragSourceListener == null) {
                    nhv.aav(5, "SFFileChooserTranseferable", "DragList or Transferable is null!");
                }
            }
            catch (Exception exception) {
                nhv.aav(5, "SFFileChooserTranseferable", "Exception! " + String.valueOf(exception));
            }
        } else if (jComponent instanceof pvw) {
            pvw pvw2 = (pvw)((Object)jComponent);
            try {
                cgf cgf2 = pvw2.toz();
                pwo2 = new pwp(cgf2);
                DragSourceListener dragSourceListener = pvw2.toy();
                if (dragSourceListener == null) {
                    nhv.aav(5, "SFFileChooserTranseferable", "DragList or Transferable is null!");
                }
            }
            catch (Exception exception) {
                nhv.aav(5, "SFFileChooserTranseferable", "Exception! " + String.valueOf(exception));
            }
        } else {
            nhv.aav(5, "SFFileChooserTranseferable", "Source does not implement SFObjectDragSource!");
        }
        return pwo2;
    }
}

