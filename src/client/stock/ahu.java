// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class ahu {
    String Name;
    SFVector3 Position;
    SFGUID GUID;
    boolean dlx;
    int dly;

    ahu(ahn ahn2) {
    }

    public String toString() {
        return "Village " + this.Name + " at position " + String.valueOf(this.Position) + " GUID " + String.valueOf(this.GUID) + " isVulnerable " + this.dlx;
    }
}

