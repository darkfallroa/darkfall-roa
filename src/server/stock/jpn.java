// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;
import spenefett.util.SFGUID;

public class jpn {
    public static final aej aP = xr.Xf;
    private final int jNn;
    private final eys jNo = new eys();
    private final kki fq;
    private final aps jNp = new ecu(this);
    private final SFGUID eIY;
    private List jNq = Collections.emptyList();

    public jpn(SFGUID sFGUID, kki kki2, int n2) {
        this.eIY = sFGUID;
        this.fq = kki2;
        this.jNn = n2;
        this.d(true);
        this.bTq();
    }

    public void dispose() {
        this.d(false);
        assert (this.jNo.isEmpty());
    }

    public final gve bTo() {
        return this.jNo;
    }

    public final SFGUID axg() {
        return this.eIY;
    }

    public final List bTp() {
        return this.jNq;
    }

    public final void bTq() {
        this.fq.kyU.l(eou.j(this.fq.kyT, this.eIY));
    }

    private void d(boolean bl2) {
        this.fq.dIH.a(bl2, ljx.class, this.jNp);
        eoq.a(bl2, this.fq, this.eIY, 1, this.jNn);
    }

    static /* synthetic */ List a(jpn jpn2, List list) {
        jpn2.jNq = list;
        return jpn2.jNq;
    }

    static /* synthetic */ eys a(jpn jpn2) {
        return jpn2.jNo;
    }
}

