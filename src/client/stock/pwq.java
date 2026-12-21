// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import spenefett.gamelogic.framework.object.SFObject;

public class pwq
extends pwo {
    private SFObject cbre = null;
    private static int cbrd = 0;

    public pwq(SFObject sFObject) {
        this.cbrb = new DataFlavor[]{pwo.cbqy};
        this.cbre = sFObject;
    }

    public synchronized Object aab(DataFlavor dataFlavor) {
        if (dataFlavor == cbqx) {
            return this.cbre;
        }
        throw new UnsupportedFlavorException(dataFlavor);
    }
}

