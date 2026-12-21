// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;

public class pws
extends pwo {
    private dxg cbrg = null;
    private static int cbrd = 0;

    public pws(dxg dxg2) {
        this.cbrb = new DataFlavor[]{pwo.cbra};
        this.cbrg = dxg2;
    }

    public synchronized Object aab(DataFlavor dataFlavor) {
        if (dataFlavor == cbra) {
            return this.cbrg;
        }
        throw new UnsupportedFlavorException(dataFlavor);
    }
}

