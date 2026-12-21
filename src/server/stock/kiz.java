// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.Transferable;
import java.awt.dnd.DragSourceListener;
import java.awt.event.InputEvent;
import java.awt.event.MouseEvent;
import javax.swing.JComponent;

public class kiz
extends gxx {
    private static ajw kxb = null;

    @Override
    public void exportAsDrag(JComponent jComponent, InputEvent inputEvent, int n2) {
        int n3 = this.getSourceActions(jComponent);
        int n4 = n3 & n2;
        if (!(inputEvent instanceof MouseEvent)) {
            n4 = 0;
        }
        if (n4 != 0) {
            if (kxb == null) {
                kxb = new ajw(new dre(null));
            }
            kxb.a(jComponent, (MouseEvent)inputEvent, n3, n4);
        } else {
            this.exportDone(jComponent, null, 0);
        }
    }

    @Override
    protected Transferable createTransferable(JComponent jComponent) {
        dkh.c(5, "SFFileChooserTranseferable", "GOING FOR GOLD");
        bmk bmk2 = null;
        if (jComponent instanceof bre) {
            bre bre2 = (bre)((Object)jComponent);
            try {
                lzg lzg2 = bre2.Vv();
                bmk2 = new lkg(lzg2);
                DragSourceListener dragSourceListener = bre2.Vw();
                if (dragSourceListener == null) {
                    dkh.c(5, "SFFileChooserTranseferable", "DragList or Transferable is null!");
                }
            }
            catch (Exception exception) {
                dkh.c(5, "SFFileChooserTranseferable", "Exception! " + exception);
            }
        } else if (jComponent instanceof elw) {
            elw elw2 = (elw)((Object)jComponent);
            try {
                esw esw2 = elw2.aEt();
                bmk2 = new asl(esw2);
                DragSourceListener dragSourceListener = elw2.Vw();
                if (dragSourceListener == null) {
                    dkh.c(5, "SFFileChooserTranseferable", "DragList or Transferable is null!");
                }
            }
            catch (Exception exception) {
                dkh.c(5, "SFFileChooserTranseferable", "Exception! " + exception);
            }
        } else {
            dkh.c(5, "SFFileChooserTranseferable", "Source does not implement SFObjectDragSource!");
        }
        return bmk2;
    }
}

