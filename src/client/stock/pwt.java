// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;

public class pwt
extends pwo {
    private duz cbrh = null;
    private static int cbrd = 0;

    public pwt(duz duz2) {
        this.cbrb = new DataFlavor[]{pwo.cbqw};
        this.cbrh = duz2;
    }

    public synchronized Object aab(DataFlavor dataFlavor) {
        if (dataFlavor == cbqw) {
            return this.cbrh;
        }
        throw new UnsupportedFlavorException(dataFlavor);
    }
}

