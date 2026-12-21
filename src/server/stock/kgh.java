// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import javax.swing.JComponent;
import javax.swing.TransferHandler;

public class kgh
extends TransferHandler {
    dkh Ua = dkh.aqz();

    public kgh() {
    }

    public kgh(String string) {
        super(string);
    }

    @Override
    protected Transferable createTransferable(JComponent jComponent) {
        dkh.c(2, this.getClass().getName(), "trying to CreateTransferable");
        if (jComponent instanceof bps) {
            guv guv2 = ((bps)jComponent).UO();
            bjc bjc2 = new bjc(guv2);
            return bjc2;
        }
        dkh.c(4, this.getClass().getName(), "Component dragged from was NOT  SFJTableWorldData");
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

