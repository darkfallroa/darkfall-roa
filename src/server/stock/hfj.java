// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hfj
extends jjp
implements hbm {
    private int bu = -1;
    private SFGUID hWG = null;

    hfj() {
        super(11530);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFGUID bpw() {
        return this.hWG;
    }

    public void iQ(SFGUID sFGUID) {
        this.hWG = sFGUID;
    }
}

