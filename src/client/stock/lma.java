// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.darkfall.SFInputRouterForDarkfall;

public class lma
implements ndf {
    final /* synthetic */ SFInputRouterForDarkfall bdjs;

    public lma(SFInputRouterForDarkfall sFInputRouterForDarkfall) {
        this.bdjs = sFInputRouterForDarkfall;
    }

    public void aac(lni lni2) {
        this.bdjs.aae(lni2);
        if (this.bdjs.aidz) {
            return;
        }
        if (this.bdjs.aad(lni2)) {
            return;
        }
        this.bdjs.bdia.btqb.aah(fsy.aaa(this.bdjs.bdia.btqa, net.bpct, lni2));
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aac((lni)object);
    }
}

