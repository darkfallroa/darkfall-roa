// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class aez
implements nvi {
    aez(aev aev2) {
    }

    @Override
    public void aaa(SFResponseBase sFResponseBase, Object object) {
        mtx mtx2 = (mtx)sFResponseBase;
        if (ovg.tsg() == null) {
            return;
        }
        if (mtx2.cxhk != null && mtx2.cxhk.length() > 0) {
            ovg.tsg().abt(mtx2.cxhk, mtx2.cxhj);
            return;
        }
        ovg.tsg().apl(mtx2.zoc);
        ovg.tsg().edb(mtx2.bmmj);
        ovg.tsg().ede(mtx2.bmpy);
    }
}

