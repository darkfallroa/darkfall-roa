// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dyj {
    public String Caption;
    public SFVector3 Position;
    public int Type;
    public int aant;
    public float Radius;
    public boolean Visible = true;

    public dyj() {
    }

    public dyj(String string, SFVector3 sFVector3, int n, int n2, float f, boolean bl) {
        this.Caption = string;
        this.Position = sFVector3;
        this.Type = n;
        this.aant = n2;
        this.Radius = f;
        this.Visible = bl;
    }
}

