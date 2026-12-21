// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import spenefett.gamelogic.framework.object.SFObject;

public class pwr
extends pwo {
    private SFObject[] cbrf = null;
    private static int cbrd = 0;

    public pwr(SFObject[] sFObjectArray) {
        this.cbrb = new DataFlavor[]{pwo.cbqz};
        this.cbrf = sFObjectArray;
    }

    public synchronized Object aab(DataFlavor dataFlavor) {
        if (dataFlavor == cbqz) {
            return this.cbrf;
        }
        throw new UnsupportedFlavorException(dataFlavor);
    }
}

