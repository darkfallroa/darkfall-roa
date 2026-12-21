// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import spenefett.util.SFGUID;

class ihf
implements aps {
    static final /* synthetic */ boolean s;
    final /* synthetic */ amh fzL;

    ihf(amh amh2) {
        this.fzL = amh2;
    }

    public void b(ivz ivz2) {
        eis eis2;
        if (!s && !amh.n(this.fzL)) {
            throw new AssertionError();
        }
        if (ivz2.jjO == null) {
            return;
        }
        if (ivz2.cC() == null) {
            return;
        }
        if (ivz2.Mc == null) {
            // empty if block
        }
        if ((eis2 = this.fzL.nk.I(ivz2.cC(), ivz2.Mc)) == null) {
            return;
        }
        ArrayList<lqj> arrayList = new ArrayList<lqj>();
        for (Object object : ivz2.jjO.values()) {
            SFGUID sFGUID = object.getGUID();
            lqj lqj2 = this.fzL.nk.hLI.fy(sFGUID);
            if (lqj2 == null) {
                inm inm2 = amh.a(this.fzL, (fbg)object);
                if (inm2 == null) continue;
                lqj2 = inm2.a(this.fzL.nk.hLI, sFGUID);
            }
            arrayList.add(lqj2);
            lqj2.c((fbg)object);
        }
        if (eis2 == this.fzL.aHN.kNU) {
            Object object;
            Collection collection = this.fzL.aHN.kNU.arS();
            object = eoq.a(collection, gft.class);
            arrayList.addAll((Collection<lqj>)object);
        }
        eis2.a(arrayList, ivz2.jjQ, ivz2.jjP);
    }

    static {
        s = !amh.class.desiredAssertionStatus();
    }
}

