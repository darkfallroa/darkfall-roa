// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;

public class bci
extends bmk {
    private kof[] bxr = null;
    private static int bah = 0;

    public bci(kof[] kofArray) {
        this.cEE = new DataFlavor[]{bmk.cEC};
        this.bxr = kofArray;
    }

    @Override
    public synchronized Object getTransferData(DataFlavor dataFlavor) {
        if (dataFlavor == cEC) {
            return this.bxr;
        }
        throw new UnsupportedFlavorException(dataFlavor);
    }
}

