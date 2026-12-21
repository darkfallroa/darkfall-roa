// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import javax.swing.JComponent;
import javax.swing.TransferHandler;

public class pwn
extends TransferHandler {
    nhv ajf = nhv.sgx();

    public pwn() {
    }

    public pwn(String string) {
        super(string);
    }

    @Override
    protected Transferable createTransferable(JComponent jComponent) {
        nhv.aav(2, this.getClass().getName(), "trying to CreateTransferable");
        if (jComponent instanceof ooz) {
            dxg dxg2 = ((ooz)jComponent).tpb();
            pws pws2 = new pws(dxg2);
            return pws2;
        }
        nhv.aav(4, this.getClass().getName(), "Component dragged from was NOT  SFJTableWorldData");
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

