// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class soy
implements hgd {
    final /* synthetic */ ovg cysq;

    soy(ovg ovg2) {
        this.cysq = ovg2;
    }

    @Override
    public void aaa(SFResponseBase sFResponseBase, Object object) {
        if (!(sFResponseBase instanceof smn)) {
            return;
        }
        smn smn2 = (smn)sFResponseBase;
        String[] stringArray = smn2.cxhi == null ? new String[]{} : smn2.cxhi;
        String[] stringArray2 = new String[stringArray.length];
        for (int i = 0; i < stringArray.length; ++i) {
            stringArray2[i] = i + 1 + ".  " + (stringArray[i] == null ? "" : stringArray[i]);
        }
        this.cysq.cysg.setListData(stringArray2);
        if (smn2.ahu != null && smn2.ahu.length() > 0) {
            this.cysq.abt(smn2.ahu, smn2.isc);
        }
    }
}

