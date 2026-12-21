// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class hzt
extends SFMessageBase
implements hbm {
    public sk dAn;
    public int bu;

    public static final hzt a(hql hql2, SFGUID sFGUID, sk sk2) {
        hzt hzt2 = (hzt)hql2.bV(18180);
        hzt2.a(sFGUID, sk2);
        return hzt2;
    }

    public hzt() {
        super(18180);
    }

    protected final void a(SFGUID sFGUID, sk sk2) {
        this.l(bvd.cXc);
        this.hD(sFGUID);
        this.dAn = sk2;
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

