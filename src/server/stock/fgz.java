// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fgz
extends jnc
implements hbm {
    private int bu = -1;
    private SFGUID Uk = null;
    public int SU = -1;
    public int SV = -1;

    fgz() {
        super(13863);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFGUID oy() {
        return this.Uk;
    }

    public void as(SFGUID sFGUID) {
        this.Uk = sFGUID;
    }
}

