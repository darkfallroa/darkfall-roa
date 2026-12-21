// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class lie
implements ndf {
    static final /* synthetic */ boolean bcdd;
    final /* synthetic */ lid bcde;

    lie(lid lid2) {
        this.bcde = lid2;
    }

    public void aac(mqs mqs2) {
        mlr mlr2 = (mlr)this.bcde.bccx.get(mqs2.qvs());
        SFGUID sFGUID = mqs2.qvt();
        lhl lhl2 = (lhl)this.bcde.bccv.get(sFGUID);
        if (mlr2 == null && !bcdd && !nfe.ahn(mlr2)) {
            throw new AssertionError();
        }
        if (lhl2 == null) {
            return;
        }
        lhl2.aaa(mqs2, mlr2);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aac((mqs)object);
    }

    static {
        bcdd = !lid.class.desiredAssertionStatus();
    }
}

