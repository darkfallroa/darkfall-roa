// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;

public class lkg
extends bmk {
    private lzg lmA = null;
    private static int bah = 0;

    public lkg(lzg lzg2) {
        this.cEE = new DataFlavor[]{bmk.cEz};
        this.lmA = lzg2;
    }

    @Override
    public synchronized Object getTransferData(DataFlavor dataFlavor) {
        if (dataFlavor == cEz) {
            return this.lmA;
        }
        throw new UnsupportedFlavorException(dataFlavor);
    }
}

