// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Insets;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.dnd.DropTargetDragEvent;
import java.awt.dnd.DropTargetDropEvent;
import java.awt.dnd.DropTargetEvent;
import java.awt.dnd.DropTargetListener;

class fep
implements DropTargetListener {
    final /* synthetic */ uo fZy;

    fep(uo uo2) {
        this.fZy = uo2;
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
                if (uo.f(this.fZy) != null) {
                    Insets insets = uo.a(this.fZy).getInsets();
                    uo.f(this.fZy).j(string, dropTargetDropEvent.getLocation().x - insets.left, dropTargetDropEvent.getLocation().y - insets.top);
                    dropTargetDropEvent.dropComplete(true);
                }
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

