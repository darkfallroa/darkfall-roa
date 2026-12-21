// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;

class aey
implements nvi {
    final /* synthetic */ aev bfk;

    aey(aev aev2) {
        this.bfk = aev2;
    }

    @Override
    public void aaa(SFResponseBase sFResponseBase, Object object) {
        if (!(sFResponseBase instanceof mqw)) {
            nhv.aav(5, this.getClass().getName(), "handleResponse() : response not sfcamerainforesponse");
            return;
        }
        mqw mqw2 = (mqw)sFResponseBase;
        this.bfk.bey = new nsk(mqw2.bmyu);
        this.bfk.bey.aab(new nsk(mqw2.bmyw));
    }
}

