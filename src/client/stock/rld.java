// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

final class rld {
    final int cnqg;
    SFVector3 Position = null;
    SFGUID saj = null;
    String ceaa = "";
    SFGUID cnqh = null;
    SFGUID cnqi = null;
    SFGUID pjv = null;
    boolean cnqf = false;

    rld(cqg cqg2, int n) {
        this.cnqg = n;
    }

    String getLabel() {
        return this.cnqg == 6 ? this.ceaa + " (Commander)" : this.ceaa;
    }
}

