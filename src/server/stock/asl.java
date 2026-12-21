// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;

public class asl
extends bmk {
    private esw bag = null;
    private static int bah = 0;

    public asl(esw esw2) {
        this.cEE = new DataFlavor[]{bmk.cEA};
        this.bag = esw2;
    }

    @Override
    public synchronized Object getTransferData(DataFlavor dataFlavor) {
        if (dataFlavor == cEA) {
            return this.bag;
        }
        throw new UnsupportedFlavorException(dataFlavor);
    }
}

