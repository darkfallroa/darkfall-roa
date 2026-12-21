// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.darkfall.SFInputRouterForDarkfall;

public class llz
implements ndf {
    final /* synthetic */ SFInputRouterForDarkfall bdjq;

    public llz(SFInputRouterForDarkfall sFInputRouterForDarkfall) {
        this.bdjq = sFInputRouterForDarkfall;
    }

    public void aaa(lne lne2) {
        if (lne2 instanceof lng) {
            this.bdjq.aaa((lmz)((lng)lne2).bdlu, ((lng)lne2).bdlv);
        }
        if (this.bdjq.aidz) {
            this.bdjq.bdia.btqb.aah(fsx.aaa(this.bdjq.bdia.btqa, net.bpct, lne2));
        } else {
            this.bdjq.bdif.bdla.aah(lne2);
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((lne)object);
    }
}

