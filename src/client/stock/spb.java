// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class spb
implements hgd {
    final /* synthetic */ ovg cyss;

    spb(ovg ovg2) {
        this.cyss = ovg2;
    }

    @Override
    public void aaa(SFResponseBase sFResponseBase, Object object) {
        mtp mtp2 = (mtp)sFResponseBase;
        String[] stringArray = mtp2.rpu();
        if (stringArray.length > 0) {
            this.cyss.byvx = stringArray[0];
        } else {
            nhv.aav(5, this.getClass().getName(), "setEditedMesh() : shader names in response has length 0. as if the mesh has 0 subsets??");
        }
    }
}

