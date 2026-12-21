// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;

public class cft
extends bmk {
    private kof dCr = null;
    private static int bah = 0;

    public cft(kof kof2) {
        this.cEE = new DataFlavor[]{bmk.cEB};
        this.dCr = kof2;
    }

    @Override
    public synchronized Object getTransferData(DataFlavor dataFlavor) {
        if (dataFlavor == cEA) {
            return this.dCr;
        }
        throw new UnsupportedFlavorException(dataFlavor);
    }
}

