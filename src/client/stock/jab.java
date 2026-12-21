// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.util.SFColorRGBA;

class jab
extends kzu {
    private final izz asyt;
    static final /* synthetic */ boolean asyu;

    public jab(izz izz2) {
        super(izz2);
        this.asyt = izz2;
    }

    @Override
    public void aaa(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        super.aaa(n, n2, n3, n4, n5, n6, n7, n8);
        ((kzy)this.aztg).aaj(this.aao((hry)this.aztf) ? this.asyt.asyq : nkh.btxu);
    }

    protected SFColorRGBA aaa(hry hry2, String string, int n, int n2, SFColorRGBA sFColorRGBA) {
        if (!asyu && !nfe.ahn(string, new Integer(n + n2))) {
            throw new AssertionError();
        }
        if (this.asyt.aax(hry2)) {
            return sfh.aac(this.asyt.axfv.axkj);
        }
        boolean bl = this.asyt.asyn.aaa(this.asyt.asyo, hry2);
        boolean bl2 = this.asyt.asyn.aab(this.asyt.asyo, hry2);
        if (!bl || this.aao(hry2)) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.asyt.asym);
        } else if (!bl2) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.asyt.asyl);
        }
        return sFColorRGBA;
    }

    private boolean aao(hry hry2) {
        deh deh2 = hry2.cxl(this.asyt.asyn.mkl().aod());
        return deh2 != null && deh2.igc() && !SFClientStateInfo.kaj().agt(deh2.getResourceType());
    }

    static {
        asyu = !izz.class.desiredAssertionStatus();
    }
}

