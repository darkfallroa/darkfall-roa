// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class drl {
    public SFGUID[] fux;
    public ngg[] yzn;

    public boolean dwj() {
        if (this.fux == null) {
            return false;
        }
        if (this.fux.length < 1) {
            return false;
        }
        for (SFGUID object : this.fux) {
            if (object != null) continue;
            return false;
        }
        if (this.yzn == null || this.yzn.length < 1) {
            return false;
        }
        for (ngg ngg2 : this.yzn) {
            if (ngg2 != null) continue;
            return false;
        }
        return true;
    }
}

