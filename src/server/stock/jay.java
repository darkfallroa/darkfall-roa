// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class jay
extends fxl
implements hbm {
    private int bu = -1;
    public int[] eeX = null;
    public SFGUID glA = null;

    jay() {
        super(21509);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFGUID aSG() {
        return this.glA;
    }

    public void hi(SFGUID sFGUID) {
        this.glA = sFGUID;
    }
}

