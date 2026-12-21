// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public class cyd
extends lts {
    public final lei egG;

    public cyd(lei lei2) {
        super(lei2, lei2.px);
        this.egG = lei2;
    }

    @Override
    public void a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        super.a(n2, n3, n4, n5, n6, n7, n8, n9);
        lzk lzk2 = this.mR(n4);
        ((att)this.lum).b(lzk2);
        ((att)this.lum).b(this.lun);
    }

    @Override
    public void b(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        super.b(n2, n3, n4, n5, n6, n7, n8, n9);
        dfv dfv2 = (dfv)this.egG.kVS.get(n5);
        Object object = dfv2.eqb;
        ((dck)this.cLe).a((evp)object);
        object = this.lun.newShiftedBy(dfv2.ane);
        ((dck)this.cLe).b((SFColorRGBA)object);
        ((dck)this.cLe).D(this.kKR == null ? "null" : (String)this.kKR);
    }

    @Override
    protected SFColorRGBA d(Object object, int n2) {
        SFColorRGBA sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        if (this.egG.isRowSelected(n2)) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.egG.kVR.gVd);
        }
        if (this.egG.fX(n2)) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.egG.kVR.gVe);
        }
        if (this.egG.e(n2, object)) {
            sFColorRGBA = sFColorRGBA.newShiftedBy(this.egG.kVR.gVf);
        }
        return sFColorRGBA;
    }

    protected lzk mR(int n2) {
        if (this.egG.isRowSelected(n2)) {
            return this.egG.kVR.gVh;
        }
        return this.egG.kVR.gVg;
    }
}

