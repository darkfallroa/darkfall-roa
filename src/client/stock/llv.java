// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import spenefett.input.darkfall.SFInputRouterForDarkfall;

public class llv
implements ndk {
    final /* synthetic */ SFInputRouterForDarkfall bdjk;

    public llv(SFInputRouterForDarkfall sFInputRouterForDarkfall) {
        this.bdjk = sFInputRouterForDarkfall;
    }

    @Override
    public final void observeEvent() {
        Iterator iterator = this.bdjk.bdic.aaa((lmm)null).iterator();
        while (iterator.hasNext()) {
            lmi lmi2 = (lmi)iterator.next();
            if (!(lmi2 instanceof lmj) || lmi2.bdjw != lll.bdbp || this.bdjk.bdic.aaj(lmi2) != null) continue;
            iterator.remove();
        }
        this.bdjk.aad(this.bdjk.bdic);
        this.bdjk.qgr();
        if (this.bdjk.bdiv) {
            this.bdjk.qgh();
        }
    }
}

