// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;

public class pwp
extends pwo {
    private cgf cbrc = null;
    private static int cbrd = 0;

    public pwp(cgf cgf2) {
        this.cbrb = new DataFlavor[]{pwo.cbqx};
        this.cbrc = cgf2;
    }

    public synchronized Object aab(DataFlavor dataFlavor) {
        if (dataFlavor == cbqx) {
            return this.cbrc;
        }
        throw new UnsupportedFlavorException(dataFlavor);
    }
}

