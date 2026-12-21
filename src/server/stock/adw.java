// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

class adw {
    SFVector3 Position;
    int ResourceType;
    String DisplayName;
    double Duration;
    double amg;
    final /* synthetic */ cnl amh;

    public adw(cnl cnl2, SFVector3 sFVector3, int n2, String string, double d2, double d3) {
        this.amh = cnl2;
        this.ResourceType = n2;
        this.DisplayName = string;
        this.Duration = d2;
        if (sFVector3 != null) {
            this.Position = new SFVector3(sFVector3);
        }
        this.amg = d3;
    }
}

