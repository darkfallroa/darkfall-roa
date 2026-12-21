// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class pxg {
    private String Name;
    private String cbst;
    private SFVector3 Position;
    private boolean cbsu;
    private int cbsv;

    public final String ugg() {
        return this.Name;
    }

    public final void byo(String string) {
        this.Name = string;
    }

    public final SFVector3 ugh() {
        return this.Position;
    }

    public final void alc(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public String toString() {
        return "Tile= " + this.Name + ", Pos = " + String.valueOf(this.Position);
    }

    public boolean ugi() {
        return this.cbsu;
    }

    public void bsl(boolean bl) {
        this.cbsu = bl;
    }

    public int ugj() {
        return this.cbsv;
    }

    public void eeb(int n) {
        this.cbsv = n;
    }

    public String ugk() {
        return this.cbst;
    }

    public void byp(String string) {
        this.cbst = string;
    }
}

