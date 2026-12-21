// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFVector3;

class qyz {
    final kvo ckfd;
    final SFComponentText ckfe;
    final SFVector3 ckff;
    final String ckfg;
    final int cupw;
    final boolean cupx;
    int csqm = -1;
    String cupy = "";

    qyz(kvo kvo2, SFComponentText sFComponentText, SFVector3 sFVector3, String string) {
        this(kvo2, sFComponentText, sFVector3, string, 0, false);
    }

    qyz(kvo kvo2, SFComponentText sFComponentText, SFVector3 sFVector3, String string, int n, boolean bl) {
        this.ckfd = kvo2;
        this.ckfe = sFComponentText;
        this.ckff = sFVector3;
        this.ckfg = string;
        this.cupw = n;
        this.cupx = bl;
    }
}

