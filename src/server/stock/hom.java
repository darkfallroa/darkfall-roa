// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class hom {
    private String Name;
    private String itq;
    private SFVector3 Position;
    private boolean itr;
    private int its;

    public final String getName() {
        return this.Name;
    }

    public final void setName(String string) {
        this.Name = string;
    }

    public final SFVector3 getPosition() {
        return this.Position;
    }

    public final void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public String toString() {
        return "Tile= " + this.Name + ", Pos = " + this.Position;
    }

    public boolean btG() {
        return this.itr;
    }

    public void lu(boolean bl2) {
        this.itr = bl2;
    }

    public int btH() {
        return this.its;
    }

    public void zU(int n2) {
        this.its = n2;
    }

    public String btI() {
        return this.itq;
    }

    public void md(String string) {
        this.itq = string;
    }
}

