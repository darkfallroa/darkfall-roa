// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;

public class bjc
extends bmk {
    private guv cvg = null;
    private static int bah = 0;

    public bjc(guv guv2) {
        this.cEE = new DataFlavor[]{bmk.cED};
        this.cvg = guv2;
    }

    @Override
    public synchronized Object getTransferData(DataFlavor dataFlavor) {
        if (dataFlavor == cED) {
            return this.cvg;
        }
        throw new UnsupportedFlavorException(dataFlavor);
    }
}

