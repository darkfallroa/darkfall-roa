// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class eha
extends alc {
    private final att flE;
    private final att Os;
    private final att Ot;
    private final dsj eKH;
    private final hcz biI = new fwt(this);
    private boolean flF;
    private hbe Ou;
    private hbe LG;

    public eha(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, boolean bl2, hbe hbe2, hbe hbe3) {
        super(bcs2, string, sFPoint, sFSize);
        this.flF = bl2;
        this.Ou = hbe2;
        this.LG = hbe3;
        this.eKH = new dsj(bcs2.JP);
        this.Os = new att((hnf)bcs2, (String)null, SFPoint.ZERO, sFSize, bcs2.byg.khP);
        this.c(this.Os);
        this.Ot = new att((hnf)bcs2, (String)null, SFPoint.ZERO, sFSize, bcs2.byg.khQ);
        this.c(this.Ot);
        this.Ot.b(bcs2.byg.kdp);
        this.flE = new att((hnf)bcs2, (String)null, SFPoint.ZERO, sFSize, bcs2.byg.khR);
        this.c(this.flE);
        this.refresh();
    }

    public void a(hbe hbe2) {
        this.Ou = hbe2;
    }

    public void f(hbe hbe2) {
        this.LG = hbe2;
    }

    public void dK(boolean bl2) {
        if (bl2 == this.flF) {
            return;
        }
        this.flF = bl2;
        this.refresh();
    }

    @Override
    protected void A() {
        super.A();
        this.d(true);
    }

    @Override
    protected void B() {
        this.d(false);
        super.B();
    }

    @Override
    protected void cK() {
        LinkedList<az> linkedList = new LinkedList<az>();
        if (this.Ou != null) {
            linkedList.add(new az(this.cM().kEC, this.Ou.h()));
        }
        linkedList.add(new az(this.cM().dEE, this.LG.h()));
        this.fvt.a(null, linkedList);
    }

    private void refresh() {
        if (this.flF != this.eKH.isStarted()) {
            this.flE.ht(!this.flF);
            this.eKH.setStarted(this.flF);
        }
    }

    public bcs cM() {
        return (bcs)this.fvt;
    }

    public amh cN() {
        return this.cM().cN();
    }

    private void d(boolean bl2) {
        this.eKH.adX().a(bl2, this.biI);
    }

    static /* synthetic */ dsj a(eha eha2) {
        return eha2.eKH;
    }

    static /* synthetic */ att b(eha eha2) {
        return eha2.flE;
    }
}

