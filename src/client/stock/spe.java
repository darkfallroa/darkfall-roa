// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class spe
implements hgd {
    final /* synthetic */ ovg cysx;

    spe(ovg ovg2) {
        this.cysx = ovg2;
    }

    @Override
    public void aaa(SFResponseBase sFResponseBase, Object object) {
        if (osn.bypo != null) {
            dwt dwt2 = osn.bypo.trh();
            dwt2.are(dwt2.jyt() + 50.0f);
            dwt2.jyo();
            mog mog2 = (mog)this.cysx.bwdk.atj(4105);
            mog2.bmpb = dwt2.jzb();
            mog2.bmpc = false;
            this.cysx.bwdk.aaa(mog2, new spf(this), null);
        }
    }
}

