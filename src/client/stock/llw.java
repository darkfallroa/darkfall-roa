// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.input.darkfall.SFInputRouterForDarkfall;

public class llw
implements ndf {
    final /* synthetic */ SFInputRouterForDarkfall bdjm;

    public llw(SFInputRouterForDarkfall sFInputRouterForDarkfall) {
        this.bdjm = sFInputRouterForDarkfall;
    }

    public void aaa(fsv fsv2) {
        if (fsv2.afsn) {
            this.bdjm.bdih.add(fsv2.aej());
            this.bdjm.bdia.btqb.aah(fsw.aaa(this.bdjm.bdia.btqa, fsv2.aej(), this.bdjm.bdid));
            this.bdjm.bdia.btqb.aah(fsw.aaa(this.bdjm.bdia.btqa, fsv2.aej(), this.bdjm.bdic));
        } else {
            this.bdjm.bdih.remove(fsv2.aej());
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((fsv)object);
    }
}

