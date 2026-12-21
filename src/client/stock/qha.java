// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;

public final class qha {
    private static final Color[] ccyj = new Color[]{new Color(46, 110, 46), new Color(140, 110, 20), new Color(150, 75, 15), new Color(100, 50, 140), new Color(160, 100, 5), new Color(30, 110, 110), new Color(25, 90, 130)};
    private static final kbp ccyk = new kbp("Arial", 9, 800, false);
    private static final kwy[] ccyl = new kwy[ccyj.length];

    private qha() {
    }

    public static kwy efo(int n) {
        if (n >= 0 && n < ccyl.length) {
            return ccyl[n];
        }
        return ccyl[0];
    }

    public static String eis(int n) {
        switch (n) {
            case 0: {
                return nfb.cdco.fjh();
            }
            case 1: {
                return nfb.cdcp.fjh();
            }
            case 2: {
                return nfb.cdcq.fjh();
            }
            case 3: {
                return nfb.cdcr.fjh();
            }
            case 4: {
                return nfb.cdcs.fjh();
            }
            case 5: {
                return nfb.cjqe.fjh();
            }
            case 6: {
                return nfb.cjqf.fjh();
            }
        }
        return "";
    }

    static {
        for (int i = 0; i < ccyj.length; ++i) {
            qha.ccyl[i] = new kwz(ccyk, new SFColorRGBA(ccyj[i]), SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, false);
        }
    }
}

