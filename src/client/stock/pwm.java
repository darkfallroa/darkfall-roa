// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import javax.swing.JComponent;
import javax.swing.TransferHandler;
import spenefett.gamelogic.framework.object.SFObject;

public class pwm
extends TransferHandler {
    nhv ajf = nhv.sgx();

    public pwm() {
    }

    public pwm(String string) {
        super(string);
    }

    @Override
    protected Transferable createTransferable(JComponent jComponent) {
        pwr pwr2 = null;
        nhv.aav(2, this.getClass().getName(), "trying to CreateTransferable(LogicObject)");
        if (jComponent instanceof pre) {
            SFObject[] sFObjectArray = ((pre)jComponent).ubm();
            pwr2 = new pwr(sFObjectArray);
            return pwr2;
        }
        nhv.aav(4, this.getClass().getName(), "Component dragged from was NOT  SFJTableObjectSpace");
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

