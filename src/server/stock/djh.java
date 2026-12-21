// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class djh
extends eon
implements hbm {
    public int bu = -1;
    public SFVector3 Position = null;
    public jei Rotation = null;

    djh() {
        super(1028);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }
}

