// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class agh {
    public String amo = "";
    public String czc = "";
    public SFVector3 czd = null;

    public agh() {
    }

    public agh(agh agh2) {
        if (agh2 == null) {
            return;
        }
        this.amo = agh2.amo;
        this.czc = agh2.czc;
        this.czd = agh2.czd;
    }

    public agh apy() {
        return new agh(this);
    }

    public String toString() {
        String string = this.czd != null ? this.czd.toString() : "null";
        return this.amo.replace(" ", "_") + ":" + this.czc.replace(" ", "_") + ":" + string;
    }
}

