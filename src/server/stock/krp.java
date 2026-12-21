// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;

class krp
implements hcz {
    private final int cKe;
    private hrr cKf;
    private dck kJc;
    private jat eqz;
    private boolean jlN = false;
    private final SFPaperdollConstants$LayerTypes br;
    static final /* synthetic */ boolean s;
    final /* synthetic */ ip eqA;

    krp(ip ip2, int n2, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        this.eqA = ip2;
        this.cKe = n2;
        if (!s && this.cKe == 0) {
            throw new AssertionError();
        }
        this.br = sFPaperdollConstants$LayerTypes;
    }

    @Override
    public final void w() {
        if (!s && this.cKf == null) {
            throw new AssertionError();
        }
        this.jlN = true;
        this.eqA.a(this.cKe, -1, this.cKf.bul());
        ip.b(this.eqA);
    }

    public boolean hasChanged() {
        return this.jlN;
    }

    public void reset() {
        hro hro2 = (hro)ip.d(this.eqA).get((Object)this.br);
        if (hro2 == null) {
            return;
        }
        this.cKf.R(hro2.Color);
        hro2.Color = this.cKf.bul();
        this.jlN = false;
        this.apz();
    }

    public void apz() {
        float f2;
        if (ip.d(this.eqA) == null) {
            return;
        }
        hro hro2 = (hro)ip.d(this.eqA).get((Object)this.br);
        if (hro2 != null && this.cKf.bul().equals(hro2.Color)) {
            f2 = 0.0f;
            this.eqz.pv(true);
        } else {
            f2 = 150.0f;
            this.eqz.pv(false);
        }
        kep kep2 = new kep(f2);
        this.kJc.D(((hbe)kep2).h());
    }

    public void a(hrr hrr2) {
        this.cKf = hrr2;
    }

    static /* synthetic */ dck a(krp krp2, dck dck2) {
        krp2.kJc = dck2;
        return krp2.kJc;
    }

    static /* synthetic */ jat a(krp krp2, jat jat2) {
        krp2.eqz = jat2;
        return krp2.eqz;
    }

    static /* synthetic */ hrr a(krp krp2) {
        return krp2.cKf;
    }

    static {
        s = !ip.class.desiredAssertionStatus();
    }
}

