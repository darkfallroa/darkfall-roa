// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class gjc
implements jlq {
    final /* synthetic */ bnn aCG;

    gjc(bnn bnn2) {
        this.aCG = bnn2;
    }

    @Override
    public void a(SFResponseBase sFResponseBase, Object object) {
        mae mae2 = (mae)sFResponseBase;
        String[] stringArray = mae2.cuG();
        if (stringArray.length > 0) {
            bnn.a(this.aCG, stringArray[0]);
        } else {
            dkh.c(5, this.getClass().getName(), "setEditedMesh() : shader names in response has length 0. as if the mesh has 0 subsets??");
        }
    }
}

