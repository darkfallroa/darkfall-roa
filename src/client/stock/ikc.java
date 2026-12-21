// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;

class ikc
implements ndk {
    static final /* synthetic */ boolean aqpz;
    final /* synthetic */ ijx aqqa;

    ikc(ijx ijx2) {
        this.aqqa = ijx2;
    }

    @Override
    public final void observeEvent() {
        if (!aqpz && !this.aqqa.Initialized) {
            throw new AssertionError();
        }
        if (this.aqqa.aqox.isEmpty()) {
            Collection collection = this.aqqa.nbk().aofx.okf().mmo();
            this.aqqa.aqox.clear();
            this.aqqa.ctnp.clear();
            for (hrv hrv2 : collection) {
                if (!(hrv2 instanceof hsc)) continue;
                this.aqqa.aqox.add(hrv2);
                if (ijx.abb(hrv2) != null) {
                    this.aqqa.ctnp.add(new rzt((hsc)hrv2));
                    continue;
                }
                this.aqqa.aqoy.add(hrv2.aobs);
            }
            this.aqqa.mrg();
            this.aqqa.nbn();
        }
    }

    static {
        aqpz = !ijx.class.desiredAssertionStatus();
    }
}

