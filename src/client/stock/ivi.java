// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;

class ivi
implements ndf {
    static final /* synthetic */ boolean asgq;
    final /* synthetic */ ivg asgr;

    ivi(ivg ivg2) {
        this.asgr = ivg2;
    }

    public void aaa(lne lne2) {
        lmn lmn2;
        SFComponent.axfu.brn("BINDING USED: " + lne2.toString());
        if (lne2 instanceof lng) {
            lmn2 = this.asgr.aaa((lng)lne2);
        } else if (lne2 instanceof lnf) {
            lmn2 = this.asgr.aaa((lnf)lne2);
        } else {
            if (!asgq) {
                throw new AssertionError(lne2);
            }
            lmn2 = null;
        }
        if (lmn2 != null) {
            this.asgr.alqn = lmn2;
            this.asgr.nns();
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((lne)object);
    }

    static {
        asgq = !ivg.class.desiredAssertionStatus();
    }
}

