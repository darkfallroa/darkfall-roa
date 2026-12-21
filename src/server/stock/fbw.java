// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class fbw {
    public String Caption;
    public SFVector3 Position;
    public int Type;
    public int fUy;
    public float Radius;
    public boolean Visible = true;

    public fbw() {
    }

    public fbw(String string, SFVector3 sFVector3, int n2, int n3, float f2, boolean bl2) {
        this.Caption = string;
        this.Position = sFVector3;
        this.Type = n2;
        this.fUy = n3;
        this.Radius = f2;
        this.Visible = bl2;
    }
}

