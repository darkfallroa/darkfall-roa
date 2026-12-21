// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class hly
implements evu {
    final /* synthetic */ ffg fcD;

    hly(ffg ffg2) {
        this.fcD = ffg2;
    }

    @Override
    public String zL() {
        return ffg.a(this.fcD).axl() ? eab.eRI.h() : eab.eRH.h();
    }

    @Override
    public eqi a(SFPoint sFPoint, SFSize sFSize) {
        gnf gnf2 = new gnf(this.fcD.cM(), null, sFPoint, sFSize, ffg.a(this.fcD).axk(), ffg.a(this.fcD).axl());
        return gnf2;
    }
}

