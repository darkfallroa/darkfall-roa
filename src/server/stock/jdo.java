// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class jdo
extends lnv
implements hbm {
    private int bu = -1;

    jdo() {
        super(11011);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public static jdo p(sf sf2, SFGUID sFGUID) {
        jdo jdo2 = (jdo)sf2.bR(11011);
        jdo2.hD(sFGUID);
        return jdo2;
    }
}

