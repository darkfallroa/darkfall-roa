// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.dnd.DropTargetDragEvent;
import java.awt.dnd.DropTargetDropEvent;
import java.awt.dnd.DropTargetEvent;
import java.awt.dnd.DropTargetListener;
import java.io.File;

class nwz
implements DropTargetListener {
    final /* synthetic */ nwx bwdx;

    nwz(nwx nwx2) {
        this.bwdx = nwx2;
    }

    @Override
    public void dragEnter(DropTargetDragEvent dropTargetDragEvent) {
    }

    @Override
    public void dragExit(DropTargetEvent dropTargetEvent) {
    }

    @Override
    public void dragOver(DropTargetDragEvent dropTargetDragEvent) {
    }

    @Override
    public void drop(DropTargetDropEvent dropTargetDropEvent) {
        Transferable transferable = dropTargetDropEvent.getTransferable();
        try {
            Object object = dropTargetDropEvent.getTransferable().getTransferData(DataFlavor.stringFlavor);
            if (object != null && object instanceof String) {
                String string = (String)object;
                String[] stringArray = string.split("\n");
                for (int i = 0; i < stringArray.length; ++i) {
                    String string2;
                    String string3 = stringArray[i];
                    File file = new File(string3);
                    String string4 = file.getName().toLowerCase();
                    if (!string4.contains(".xml")) {
                        return;
                    }
                    String string5 = file.getParent().toLowerCase();
                    if (string5.equals(string2 = this.bwdx.tfb().toString().toLowerCase())) {
                        return;
                    }
                    string4 = string4.replace(".xml", ".xlk");
                    String string6 = String.valueOf(this.bwdx.tfb()) + "\\" + string4;
                    lqo lqo2 = new lqo(string6);
                    lqq.aab(lqo2, string3);
                }
                this.bwdx.updateUI();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    @Override
    public void dropActionChanged(DropTargetDragEvent dropTargetDragEvent) {
    }
}

