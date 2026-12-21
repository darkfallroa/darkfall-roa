// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import spenefett.util.SFGUID;

public class ewy {
    public static final aej aP = xr.Xf;
    private final kki fq;
    private final kwk aHN;
    private final eys fGs = new eys();
    private final aps fGt = new jm(this);
    private final aps fGu = new jl(this);
    private final aps fGv = new jj(this);
    private SFGUID cZe;
    private final Map fGw = new HashMap();

    public ewy(kki kki2, kwk kwk2) {
        this.fq = kki2;
        this.aHN = kwk2;
        assert (kax.bz(this.aHN));
        this.d(true);
    }

    public void dispose() {
        this.d(false);
        assert (this.fGs.isEmpty());
    }

    public final gve aJY() {
        return this.fGs;
    }

    public final boolean aJZ() {
        return this.cZe != null;
    }

    public final Map aKa() {
        return Collections.unmodifiableMap(this.fGw);
    }

    private void gy(SFGUID sFGUID) {
        if (this.cZe != null) {
            return;
        }
        this.cZe = sFGUID;
    }

    private void d(boolean bl2) {
        this.fq.dIH.a(bl2, vh.class, this.fGt);
        this.fq.dIH.a(bl2, hwb.class, this.fGv);
        this.fq.dIH.a(bl2, huh.class, this.fGu);
    }

    static /* synthetic */ void a(ewy ewy2, SFGUID sFGUID) {
        ewy2.gy(sFGUID);
    }

    static /* synthetic */ SFGUID a(ewy ewy2) {
        return ewy2.cZe;
    }

    static /* synthetic */ Map b(ewy ewy2) {
        return ewy2.fGw;
    }

    static /* synthetic */ eys c(ewy ewy2) {
        return ewy2.fGs;
    }

    static /* synthetic */ SFGUID b(ewy ewy2, SFGUID sFGUID) {
        ewy2.cZe = sFGUID;
        return ewy2.cZe;
    }
}

