// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class giv
extends SFMessageBase
implements hbm {
    public lni hpu;
    public int bu;

    public static final giv a(hql hql2, SFGUID sFGUID, lni lni2) {
        giv giv2 = (giv)hql2.bV(18179);
        giv2.a(sFGUID, lni2);
        return giv2;
    }

    public giv() {
        super(18179);
    }

    protected final void a(SFGUID sFGUID, lni lni2) {
        this.l(sFGUID);
        this.hD(bvd.cXc);
        this.hpu = lni2;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    @Override
    public int ac() {
        return this.bu;
    }
}

