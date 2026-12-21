// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import javax.swing.JComponent;
import javax.swing.TransferHandler;

public class cop
extends TransferHandler {
    dkh Ua = dkh.aqz();

    public cop() {
    }

    public cop(String string) {
        super(string);
    }

    @Override
    protected Transferable createTransferable(JComponent jComponent) {
        bci bci2 = null;
        dkh.c(2, this.getClass().getName(), "trying to CreateTransferable(LogicObject)");
        if (jComponent instanceof jni) {
            kof[] kofArray = ((jni)jComponent).bSG();
            bci2 = new bci(kofArray);
            return bci2;
        }
        dkh.c(4, this.getClass().getName(), "Component dragged from was NOT  SFJTableObjectSpace");
        return null;
    }

    @Override
    public int getSourceActions(JComponent jComponent) {
        return 1;
    }

    @Override
    public boolean canImport(JComponent jComponent, DataFlavor[] dataFlavorArray) {
        return false;
    }
}

