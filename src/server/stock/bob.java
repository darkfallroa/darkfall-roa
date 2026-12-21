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

class bob
implements DropTargetListener {
    final /* synthetic */ krn aOg;

    bob(krn krn2) {
        this.aOg = krn2;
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
                for (int i2 = 0; i2 < stringArray.length; ++i2) {
                    String string2;
                    String string3 = stringArray[i2];
                    File file = new File(string3);
                    String string4 = file.getName().toLowerCase();
                    if (!string4.contains(".xml")) {
                        return;
                    }
                    String string5 = file.getParent().toLowerCase();
                    if (string5.equals(string2 = this.aOg.cfs().toString().toLowerCase())) {
                        return;
                    }
                    string4 = string4.replace(".xml", ".xlk");
                    String string6 = this.aOg.cfs() + "\\" + string4;
                    jtz jtz2 = new jtz(string6);
                    kqo.c(jtz2, string3);
                }
                this.aOg.updateUI();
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

