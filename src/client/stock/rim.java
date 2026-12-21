// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public final class rim {
    public String Tile;
    public String cmzx;
    public SFVector3 Position;
    public nir Rotation;
    public SFVector3 cmzy;

    public String toString() {
        return this.cmzx + " at " + String.valueOf(this.Position) + " (anchor " + String.valueOf(this.cmzy) + ", tile " + this.Tile + ")";
    }
}

