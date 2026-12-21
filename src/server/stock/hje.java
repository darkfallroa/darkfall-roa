// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hje {
    public final SFGUID kb;
    public final String fG;
    public final SFVector3 Position;
    public final int ResourceType;

    public hje(gfl gfl2, int n2) {
        this.kb = gfl2.fGE[n2];
        this.fG = gfl2.fGF[n2];
        this.Position = gfl2.fGG[n2];
        this.ResourceType = gfl2.fGH[n2];
    }

    public String toString() {
        return "GUID " + this.kb + " Name " + this.fG + " Position " + this.Position + " RT " + this.ResourceType;
    }
}

