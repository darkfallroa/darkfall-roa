// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class dju
extends egc
implements djv {
    private ihz esY;

    public dju(bcs bcs2, String string, SFPoint sFPoint, hcz hcz2, boolean bl2) {
        super(bcs2, string, sFPoint, dju.b(bcs2, bl2), bl2 ? bcs2.byP : bcs2.byQ, new coz(hcz2), new pi(true), new ahq(true), new kwl(true));
        this.esY = new ihz(bcs2, null, SFPoint.ZERO, dju.b(bcs2, bl2), bl2);
        this.y(this.esY);
    }

    public static final SFSize b(bcs bcs2, boolean bl2) {
        fkr fkr2 = bl2 ? bcs2.byP : bcs2.byQ;
        int n2 = bcs2.bAJ.sP().getValue();
        iri iri2 = fkr2.ggb.iWk.Tl;
        if (bl2) {
            int n3 = iri2.bIu() + ihz.iSI.W * n2 + iri2.bIw();
            int n4 = iri2.bIv() + ihz.iSI.H + iri2.bIx();
            return new SFSize(n3, n4);
        }
        int n5 = iri2.bIu() + ihz.iSI.W + iri2.bIw();
        int n6 = iri2.bIv() + ihz.iSI.H * n2 + iri2.bIx();
        return new SFSize(n5, n6);
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        return this.esY.persistentPersist(sFPersistence);
    }

    @Override
    public void A() {
        super.A();
        this.fx(0.6f);
    }
}

