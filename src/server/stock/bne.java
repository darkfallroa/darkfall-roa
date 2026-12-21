// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bne {
    public static final aej aP = xr.Xf;
    private final kki fq;
    private final kwk aHN;
    private final hts aHI;
    private final eys cFn = new eys();
    private final eys cFo = new eys();
    private final aps cFp = new dhr(this);
    private final hcz crt = new dhm(this);
    private SFGUID cFq;
    private bie cFr;
    private boolean cFs;

    public bne(kki kki2, kwk kwk2, hts hts2) {
        this.fq = kki2;
        this.aHN = kwk2;
        this.aHI = hts2;
        this.d(true);
    }

    public void dispose() {
        this.d(false);
        assert (this.cFn.isEmpty());
    }

    public final boolean a(ixw ixw2) {
        if (this.cFq == null) {
            return false;
        }
        if (!ixw2.cC().equals(this.cFq)) {
            return false;
        }
        this.cFr = null;
        this.cFn.aKM();
        return true;
    }

    public final boolean SQ() {
        return this.cFr != null;
    }

    public final bie SR() {
        assert (this.SQ());
        return this.cFr;
    }

    public final boolean b(ge ge2, gft gft2, aur aur2) {
        aur aur3 = (aur)ge2.a(aur2);
        if (aur3 == null) {
            return this.b(gft2, aur2);
        }
        while (aur3 != null) {
            if (this.b(ge2, gft2, aur3)) {
                return true;
            }
            aur3 = (aur)ge2.b(aur3);
        }
        return false;
    }

    public final boolean b(gft gft2, aur aur2) {
        return gft2 != null && aur2 != null;
    }

    public final void SS() {
        ady ady2 = ady.d(this.fq.kyT, this.aHN.gQ);
        ady2.amm = true;
        this.fq.kyU.l(ady2);
    }

    public final gve ST() {
        return this.cFn;
    }

    public final gve SU() {
        return this.cFo;
    }

    public final void a(bie bie2) {
        cgs cgs2 = cgs.d(this.fq.kyT);
        cgs2.SkillType = bie2.Type;
        cgs2.hD(this.aHN.gQ);
        this.fq.kyU.l(cgs2);
    }

    public final boolean SV() {
        return this.cFs;
    }

    private void a(SFGUID sFGUID, bie bie2) {
        this.cFq = sFGUID;
        this.cFr = bie2;
        this.cFn.aKM();
    }

    private void Fb() {
        boolean bl2 = false;
        izs izs2 = this.aHI.bxi();
        if (izs2.jrg && izs2.jrf.hWb.c(bie.ctS)) {
            bl2 = true;
        }
        if (bl2 != this.cFs) {
            this.cFs = bl2;
            this.SW();
        }
    }

    private void SW() {
        this.cFo.aKM();
    }

    private void d(boolean bl2) {
        this.fq.dIH.a(bl2, dim.class, this.cFp);
        this.aHI.bxh().a(bl2, this.crt);
    }

    static /* synthetic */ bie a(bne bne2) {
        return bne2.cFr;
    }

    static /* synthetic */ void a(bne bne2, SFGUID sFGUID, bie bie2) {
        bne2.a(sFGUID, bie2);
    }

    static /* synthetic */ void b(bne bne2) {
        bne2.Fb();
    }
}

