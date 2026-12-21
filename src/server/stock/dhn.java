// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import spenefett.util.SFVector2;

public class dhn {
    public static final aej aP = xr.Xf;
    private final kki fq;
    private final eys erD = new eys();
    private final kqd erE = new kqd();
    private final Map cQX = new HashMap();
    private final aps erF = new jyk(this);
    private final aps erG = new jzg(this);

    private static void a(iqm iqm2, jly jly2) {
        iqm2.a(jly2.Ou);
        iqm2.g(new SFVector2(jly2.egB.x, jly2.egB.z));
        iqm2.setRotation(jly2.Rotation);
        iqm2.a(jly2.auR);
    }

    public dhn(kki kki2, kwk kwk2) {
        assert (kax.bz(kwk2));
        this.fq = kki2;
        this.d(true);
    }

    public void dispose() {
        this.d(false);
        assert (this.erD.isEmpty());
        assert (this.erE.isEmpty());
    }

    public final gve apT() {
        return this.erD;
    }

    public final gve apU() {
        return this.erE;
    }

    public final Collection apV() {
        return Collections.unmodifiableCollection(this.cQX.values());
    }

    private void d(boolean bl2) {
        this.fq.dIH.a(bl2, jly.class, this.erF);
        this.fq.dIH.a(bl2, no.class, this.erG);
    }

    static /* synthetic */ Map a(dhn dhn2) {
        return dhn2.cQX;
    }

    static /* synthetic */ kki b(dhn dhn2) {
        return dhn2.fq;
    }

    static /* synthetic */ void b(iqm iqm2, jly jly2) {
        dhn.a(iqm2, jly2);
    }

    static /* synthetic */ eys c(dhn dhn2) {
        return dhn2.erD;
    }

    static /* synthetic */ kqd d(dhn dhn2) {
        return dhn2.erE;
    }
}

