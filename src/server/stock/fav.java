// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class fav
extends ids {
    private final hdz fTU;
    private final wg fTV;
    private final dck cQT;
    private final hbe fTW;
    private final Object fzN;
    private final hcz fTX = new dxh(this);
    private final aps baI = new dxe(this);
    private boolean Initialized;
    private int Vk;
    private boolean fTY;
    private lmh F;

    public fav(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, wg wg2, hbe hbe2, Object object) {
        super(hnf2, string, sFPoint, sFSize, wg2.Vh);
        assert (hbe2 != null);
        this.fTV = wg2;
        this.fTW = hbe2;
        this.fzN = object;
        this.fTU = new hdz(hnf2.cvq, true);
        this.Vk = this.fTV.Vk;
        this.cQT = new dck(this.fvt, null, SFPoint.ZERO, sFSize, this.fTV.Vi, "");
        this.c(this.cQT);
    }

    public lmh aLK() {
        return this.F;
    }

    public final boolean isCompleted() {
        return this.fTY;
    }

    public final Object aHR() {
        assert (this.fTY);
        return this.fzN;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.fTU.aM(1.0);
        this.d(true);
        this.aLL();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        this.fTU.stop();
        this.Initialized = false;
        super.B();
    }

    @Override
    protected boolean a(int n2, boolean bl2, Set set) {
        assert (kax.Gm(n2));
        assert (kax.nt(bl2));
        assert (kax.bz(set));
        return false;
    }

    protected lmh a(fef fef2) {
        return null;
    }

    protected lmh a(hbx hbx2) {
        return null;
    }

    private void aLL() {
        String string = this.fTW.h();
        if (this.fTV.Vj != null) {
            string = string + this.fTV.Vj.a(new vv(this.Vk)).h();
        }
        this.cQT.D(string);
    }

    private void aLM() {
        this.fTY = true;
        kca kca2 = (kca)this.aFV();
        this.fvt.v(kca2);
    }

    protected bcs cM() {
        return (bcs)this.fvt;
    }

    protected amh cN() {
        return this.cM().cN();
    }

    private void d(boolean bl2) {
        this.fTU.bpa().a(bl2, this.fTX);
        this.cN().cP(bl2);
        this.cN().aIy.a(bl2, this.baI);
    }

    static /* synthetic */ int a(fav fav2) {
        return fav2.Vk--;
    }

    static /* synthetic */ int b(fav fav2) {
        return fav2.Vk;
    }

    static /* synthetic */ void c(fav fav2) {
        fav2.aLM();
    }

    static /* synthetic */ void d(fav fav2) {
        fav2.aLL();
    }

    static /* synthetic */ lmh a(fav fav2, lmh lmh2) {
        fav2.F = lmh2;
        return fav2.F;
    }
}

